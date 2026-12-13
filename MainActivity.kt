package com.financeconnect.app

import android.os.Bundle
import android.content.Intent
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF123B70)
private val Blue = Color(0xFF1769D2)
private val Pale = Color(0xFFF2F7FF)

data class Enquiry(val customer: String, val phone: String, val service: String, val note: String, val status: String = "Pending")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FinanceConnectApp() }
    }
}

@Composable
fun FinanceConnectApp() {
    var bengali by remember { mutableStateOf(false) }
    var page by remember { mutableStateOf("login") }
    var role by remember { mutableStateOf("Customer") }
    var selectedService by remember { mutableStateOf("Personal Loan") }
    var signedIn by remember { mutableStateOf(false) }
    val enquiries = remember { mutableStateListOf<Enquiry>() }
    val staff = remember { mutableStateListOf("Staff Member 1") }

    MaterialTheme(colorScheme = lightColorScheme(primary = Blue, secondary = Navy, background = Pale)) {
        Surface(Modifier.fillMaxSize(), color = Pale) {
            Column {
                Header(bengali) { bengali = !bengali }
                when (page) {
                    "login" -> LoginScreen(bengali, onLogin = { chosenRole ->
                        role = chosenRole
                        signedIn = true
                        page = if (chosenRole == "Admin") "admin" else if (chosenRole == "Staff") "staff" else "home"
                    })
                    "home" -> CustomerHome(bengali, onChoose = { selectedService = it; page = "enquiry" },
                        onMyEnquiries = { page = "tracking" }, onLogout = { page = "login"; signedIn = false })
                    "enquiry" -> EnquiryForm(bengali, selectedService, onBack = { page = "home" }, onSubmit = { customer, phone, note ->
                        enquiries.add(Enquiry(customer, phone, selectedService, note))
                        page = "tracking"
                    })
                    "tracking" -> TrackingScreen(bengali, enquiries.filter { role == "Admin" || it.customer.isNotBlank() },
                        onBack = { page = if (role == "Customer") "home" else "admin" })
                    "admin" -> AdminDashboard(bengali, enquiries, staff,
                        onEnquiries = { page = "tracking" }, onLogout = { page = "login"; signedIn = false })
                    "staff" -> StaffDashboard(bengali, enquiries, onLogout = { page = "login"; signedIn = false })
                }
            }
        }
    }
}

@Composable
private fun Header(bn: Boolean, onLanguage: () -> Unit) {
    Row(Modifier.fillMaxWidth().background(Navy).padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Column {
            Text("Finance Connect", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
            Text(if (bn) "আপনার আর্থিক পরিষেবার সঙ্গী" else "Your Financial Services Partner",
                color = Color.White.copy(alpha = .86f), fontSize = 12.sp)
        }
        TextButton(onClick = onLanguage) { Text(if (bn) "English" else "বাংলা", color = Color.White) }
    }
}

@Composable
private fun LoginScreen(bn: Boolean, onLogin: (String) -> Unit) {
    var mobile by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("Customer") }
    var showInfo by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.Center) {
        Text(if (bn) "স্বাগতম!" else "Welcome!", fontSize = 28.sp, color = Navy, fontWeight = FontWeight.Bold)
        Text(if (bn) "Finance Connect-এ প্রবেশ করুন" else "Sign in to Finance Connect", color = Color.Gray)
        Spacer(Modifier.height(20.dp))
        OutlinedTextField(mobile, { mobile = it }, modifier = Modifier.fillMaxWidth(),
            label = { Text(if (bn) "মোবাইল নম্বর (ডেমো)" else "Mobile number (demo)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone), singleLine = true)
        Spacer(Modifier.height(14.dp))
        Text(if (bn) "ব্যবহারকারীর ধরন (শুধু ডেমো)" else "Choose demo role", color = Navy, fontWeight = FontWeight.SemiBold)
        listOf("Customer", "Staff", "Admin").forEach { item ->
            Row(Modifier.fillMaxWidth().clickable { role = item }.padding(vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = role == item, onClick = { role = item })
                Text(when {
                    bn && item == "Customer" -> "Customer / গ্রাহক"
                    bn && item == "Staff" -> "Staff / কর্মী"
                    bn && item == "Admin" -> "Admin / অ্যাডমিন"
                    else -> item
                })
            }
        }
        Button(onClick = { onLogin(role) }, modifier = Modifier.fillMaxWidth(),
            enabled = mobile.filter { it.isDigit() }.length >= 10) {
            Text(if (bn) "Demo Login" else "Continue (Demo)")
        }
        Spacer(Modifier.height(10.dp))
        TextButton(onClick = { showInfo = !showInfo }) {
            Text(if (bn) "ডেমো সম্পর্কে" else "About this demo")
        }
        if (showInfo) Text(
            if (bn) "এটি পরীক্ষামূলক লগইন। আসল OTP বা Admin নিরাপত্তা এখনও যুক্ত হয়নি।" else
                "Demo-only sign-in. No real OTP, password verification, or secure role permissions are active yet.",
            color = Color.Gray, fontSize = 12.sp)
    }
}

@Composable
private fun CustomerHome(bn: Boolean, onChoose: (String) -> Unit, onMyEnquiries: () -> Unit, onLogout: () -> Unit) {
    val context = LocalContext.current
    val services = listOf("Bank Account", "Personal Loan", "Business Loan", "LAP Loan", "Credit Card", "Insurance", "Demat Account", "Other Enquiry")
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Card(colors = CardDefaults.cardColors(containerColor = Blue), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.fillMaxWidth().padding(18.dp)) {
                Text(if (bn) "সব আর্থিক পরিষেবা এক জায়গায়" else "Financial services made simpler",
                    color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(if (bn) "পরিষেবা বেছে Enquiry জমা দিন।" else "Choose a service and send an enquiry.",
                    color = Color.White.copy(alpha = .9f))
            }
        }
        Spacer(Modifier.height(16.dp))
        Text(if (bn) "পরিষেবাসমূহ" else "Our Services", color = Navy, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(services) { service ->
                Card(Modifier.fillMaxWidth().clickable { onChoose(service) },
                    colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("◆", color = Blue, fontSize = 20.sp)
                        Spacer(Modifier.width(12.dp))
                        Text(if (bn) translateService(service) else service, color = Navy, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.weight(1f))
                        Text("›", color = Blue, fontSize = 24.sp)
                    }
                }
            }
        }
        OutlinedButton(onClick = onMyEnquiries, modifier = Modifier.fillMaxWidth()) {
            Text(if (bn) "আমার Enquiry" else "My Enquiries")
        }
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/919232717351"))
                context.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF16845B))
        ) {
            Text(if (bn) "WhatsApp-এ যোগাযোগ করুন" else "Contact us on WhatsApp")
        }
        TextButton(onClick = onLogout, modifier = Modifier.align(Alignment.CenterHorizontally)) {
            Text(if (bn) "Logout" else "Sign out")
        }
    }
}

private fun translateService(s: String) = when (s) {
    "Bank Account" -> "ব্যাঙ্ক অ্যাকাউন্ট"
    "Personal Loan" -> "পার্সোনাল লোন"
    "Business Loan" -> "বিজনেস লোন"
    "LAP Loan" -> "LAP লোন"
    "Credit Card" -> "ক্রেডিট কার্ড"
    "Insurance" -> "ইনস্যুরেন্স"
    "Demat Account" -> "ডিম্যাট অ্যাকাউন্ট"
    else -> "অন্যান্য Enquiry"
}

@Composable
private fun EnquiryForm(bn: Boolean, service: String, onBack: () -> Unit,
                        onSubmit: (String, String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        TextButton(onClick = onBack) { Text("← " + if (bn) "ফিরে যান" else "Back") }
        Text(if (bn) "Enquiry Form" else "Enquiry Form", color = Navy, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text(if (bn) "পরিষেবা: ${translateService(service)}" else "Service: $service", color = Blue)
        Spacer(Modifier.height(14.dp))
        OutlinedTextField(name, { name = it }, modifier = Modifier.fillMaxWidth(),
            label = { Text(if (bn) "আপনার নাম" else "Full name") }, singleLine = true)
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(phone, { phone = it }, modifier = Modifier.fillMaxWidth(),
            label = { Text(if (bn) "মোবাইল নম্বর" else "Mobile number") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone), singleLine = true)
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(note, { note = it }, modifier = Modifier.fillMaxWidth(),
            label = { Text(if (bn) "বিস্তারিত (ঐচ্ছিক)" else "Details (optional)") }, minLines = 3)
        Spacer(Modifier.height(16.dp))
        Button(onClick = { onSubmit(name.trim(), phone.trim(), note.trim()) },
            enabled = name.isNotBlank() && phone.filter { it.isDigit() }.length >= 10,
            modifier = Modifier.fillMaxWidth()) { Text(if (bn) "Enquiry জমা দিন" else "Submit Enquiry") }
        Text(if (bn) "এটি ডেমো: তথ্য এই ডিভাইসের মেমরিতে সাময়িকভাবে থাকে।" else
            "Demo only: entries are held in app memory and are not uploaded or permanently saved.",
            color = Color.Gray, fontSize = 11.sp, modifier = Modifier.padding(top = 12.dp))
    }
}

@Composable
private fun TrackingScreen(bn: Boolean, entries: List<Enquiry>, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        TextButton(onClick = onBack) { Text("← " + if (bn) "ফিরে যান" else "Back") }
        Text(if (bn) "Enquiry List" else "Enquiry List", color = Navy, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        if (entries.isEmpty()) Text(if (bn) "এখনও কোনও Enquiry নেই।" else "No enquiries yet.", modifier = Modifier.padding(top = 20.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(entries) { entry ->
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(14.dp)) {
                        Text(entry.service, color = Navy, fontWeight = FontWeight.Bold)
                        Text("${entry.customer} • ${entry.phone}")
                        if (entry.note.isNotBlank()) Text(entry.note, color = Color.Gray)
                        Text(if (bn) "অবস্থা: ${entry.status}" else "Status: ${entry.status}", color = Blue)
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminDashboard(bn: Boolean, entries: List<Enquiry>, staff: List<String>,
                           onEnquiries: () -> Unit, onLogout: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(if (bn) "Admin Dashboard" else "Admin Dashboard", color = Navy, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text(if (bn) "ডেমো কন্ট্রোল প্যানেল" else "Demo control panel", color = Color.Gray)
        Spacer(Modifier.height(14.dp))
        SummaryCard(if (bn) "মোট Enquiry" else "Total Enquiries", entries.size.toString())
        SummaryCard(if (bn) "Staff সদস্য" else "Staff Members", staff.size.toString())
        SummaryCard(if (bn) "Pending Commission" else "Pending Commission", "₹0")
        Button(onClick = onEnquiries, modifier = Modifier.fillMaxWidth()) {
            Text(if (bn) "সব Enquiry দেখুন" else "View All Enquiries")
        }
        Spacer(Modifier.height(12.dp))
        Text(if (bn) "Staff তালিকা" else "Staff list", color = Navy, fontWeight = FontWeight.Bold)
        staff.forEach { Text("• $it", modifier = Modifier.padding(5.dp)) }
        Text(if (bn) "Staff তৈরি, কমিশন সেট ও Payment confirmation পরবর্তী backend ধাপে যুক্ত হবে।"
            else "Creating staff accounts, setting commission rates and confirming payouts will be added with the secure backend.",
            color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(top = 10.dp))
        Spacer(Modifier.weight(1f))
        TextButton(onClick = onLogout, modifier = Modifier.align(Alignment.CenterHorizontally)) { Text("Logout") }
    }
}

@Composable
private fun StaffDashboard(bn: Boolean, entries: List<Enquiry>, onLogout: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(if (bn) "Staff Dashboard" else "Staff Dashboard", color = Navy, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        SummaryCard(if (bn) "আপনার Enquiry" else "Your Enquiries (demo)", entries.size.toString())
        SummaryCard(if (bn) "আপনার Commission" else "Your Commission (demo)", "₹0")
        Text(if (bn) "Staff-এর Customer ও Commission রিপোর্ট backend যুক্ত হলে আলাদা করে দেখানো হবে।"
            else "Staff-specific customer records and commission reports will be connected to the backend.",
            color = Color.Gray, fontSize = 12.sp)
        Spacer(Modifier.weight(1f))
        TextButton(onClick = onLogout, modifier = Modifier.align(Alignment.CenterHorizontally)) { Text("Logout") }
    }
}

@Composable
private fun SummaryCard(title: String, value: String) {
    Card(Modifier.fillMaxWidth().padding(bottom = 9.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(14.dp)) {
        Row(Modifier.fillMaxWidth().padding(17.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(title, color = Navy, fontWeight = FontWeight.Medium)
            Text(value, color = Blue, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        }
    }
}
