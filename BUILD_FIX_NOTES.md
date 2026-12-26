# Build fix

The workflow now installs only Android platform-tools via setup-android, then installs Android API 35 and build-tools 35.0.0 directly with sdkmanager. This avoids the retired SDK package named `tools`.