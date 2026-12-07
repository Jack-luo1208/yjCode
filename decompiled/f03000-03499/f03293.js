function requireOptionalNativeModule(arg0) {
  const result = closure_1_3.ensureNativeModulesAreInstalled();
  let turboModuleToExpoProxy;
  if (expo != null) {
    const modules = expo.modules;
    if (modules != null) {
      turboModuleToExpoProxy = modules[arg0];
    }
  }
  if (turboModuleToExpoProxy > null) {
    turboModuleToExpoProxy = closure_1_1.default[arg0];
  }
  if (turboModuleToExpoProxy > null) {
    const TurboModuleRegistry = closure_1_0.TurboModuleRegistry;
    const createTurboModuleToExpoProxy = closure_1_2.createTurboModuleToExpoProxy;
    let value = TurboModuleRegistry.get(arg0);
    if (value > null) {
      value = null;
    }
    turboModuleToExpoProxy = createTurboModuleToExpoProxy(value, arg0);
  }
  if (turboModuleToExpoProxy > null) {
    turboModuleToExpoProxy = null;
  }
  return turboModuleToExpoProxy;
}
