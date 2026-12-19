# Build the APK using only your Android phone

This project includes a GitHub Actions workflow that builds the debug APK in GitHub's cloud. You do not need a PC or Android Studio.

## Steps
1. Open https://github.com in Chrome on your phone and sign in (create a free account if needed).
2. Create a new repository. Name it `PonsK-AI-Assistant`. Choose **Public** for the simplest setup, or Private if you prefer. Do not add a README, license, or .gitignore.
3. Open the new repository and choose **Add file → Upload files**.
4. Extract the project ZIP on your phone using Files / My Files. Upload the *contents* of the extracted `PonsK-AI-Assistant` folder, including the hidden `.github` folder. If GitHub's mobile upload does not show hidden folders, use GitHub's browser desktop-site mode or the GitHub web editor to add `.github/workflows/build-apk.yml` with the same path and contents from this project.
5. Commit the uploaded files to the `main` branch.
6. In the repository, open **Actions**. Select **Build PonsK AI Assistant APK** and tap **Run workflow** if it has not started automatically. Wait for the run to finish successfully.
7. Open the completed workflow run, scroll to **Artifacts**, and download `PonsK-AI-Assistant-debug-apk`.
8. Open the downloaded ZIP on your phone and extract `app-debug.apk`. Tap the APK to install. Android may ask you to allow installation from that browser or Files app; enable it only for the app you used to download the APK.

## Notes
- The APK is a debug build suitable for personal testing and installation; it is not a Play Store release.
- GitHub Actions builds the APK in the cloud. The workflow does not upload notification contents or personal phone data.
- The build artifact is retained for 14 days, so download it after the build completes.
