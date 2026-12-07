function hasConstantsManifest() {
  let expoConfig = closure_1_1.default.expoConfig;
  const _Object = Object;
  if (expoConfig > null) {
    expoConfig = {};
  }
  return keys(expoConfig).length;
}
