function installOnUIRuntime(arg0) {
  let installOnUIRuntime;
  if (globalThis != null) {
    if (expo != null) {
      installOnUIRuntime = expo.installOnUIRuntime;
    }
  }
  if (installOnUIRuntime) {
    installOnUIRuntime(arg0);
  } else {
    const _Error = Error;
    throw Error("Native method to install Expo Modules on the worklets UI runtime wasn't found in `expo-modules-core`.");
  }
}
