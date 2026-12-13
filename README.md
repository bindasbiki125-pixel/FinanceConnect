# Finance Connect — Android Demo Starter

## Open and run
1. Extract the ZIP.
2. Open the `FinanceConnect` folder in Android Studio.
3. Use JDK 17 and allow Gradle sync.
4. Run on an Android emulator or a connected Android phone.

## Current demo features
- Blue/white Finance Connect branding
- English/Bengali language toggle
- Demo login screen with Customer, Staff and Admin role selection
- Customer service categories and enquiry form
- WhatsApp contact button configured with the contact number supplied for this app
- In-memory enquiry list / tracking preview
- Admin and Staff dashboard previews

## Important: not production-ready
This is a source-code starter project, not a compiled APK. The role selector is for UI demonstration only; it does NOT authenticate users or secure admin access. Enquiries are kept only in app memory and disappear when the app process restarts. No real OTP, cloud database, staff permissions, commission ledger, or payment processing is connected.

Do not enter real customer personal, identity, banking, or financial data in this demo.

## Required before public launch
- Configure Firebase project and Phone Authentication
- Add Firestore database and strict security rules
- Provision Admin account securely; do not allow public Admin registration
- Implement staff role permissions and audit logs
- Add consent, privacy policy, data retention and deletion workflows
- Test OTP delivery, access controls, backups and app security


## Build an APK using only your Android phone (cloud build)
This project includes a GitHub Actions workflow at `.github/workflows/android-build.yml`.

1. On your Android phone, sign in to GitHub in Chrome and create a new **private** repository named `FinanceConnect`.
2. Upload the contents of this ZIP into the repository (make sure `.github/workflows/android-build.yml` is included; enable showing hidden files if needed).
3. Open the repository's **Actions** tab and enable Actions if GitHub asks.
4. Select **Build Finance Connect APK** and tap **Run workflow** (or push/commit to `main` to trigger it).
5. When the run finishes successfully, open that workflow run, find **Artifacts**, and download `finance-connect-debug-apk`.
6. Extract the downloaded artifact ZIP. It contains `app-debug.apk`. Install it on your Android phone and allow installation from that source if Android asks.

This uses GitHub's cloud runner; no laptop is required. GitHub account and internet access are required. A debug APK is for testing, not Play Store release.

Security note: keep the repository private while developing. Do not add Firebase service secrets, real customer information, OTP credentials, bank documents, or production keys to source files. The current app remains a demo with mock role selection and in-memory enquiries; it is not safe for real customer onboarding until authentication, database security rules, privacy/consent flows and role permissions are implemented and tested.
