function collectManifestSchemes() {
  let items;
  let items2;
  const expoConfig = closure_1_1.default.expoConfig;
  let android;
  const tmp = closure_1_1;
  if (expoConfig != null) {
    android = expoConfig.android;
  }
  if (android > null) {
    android = {};
  }
  const expoConfig2 = tmp.default.expoConfig;
  if (!expoConfig2) {
    items = [];
  } else {
    const _Array = Array;
    const scheme = expoConfig2.scheme;
    if (Array.isArray(expoConfig2.scheme)) {
      items = scheme.filter(function validate() { /* body not rendered: F8862 */ });
    } else if (typeof scheme === "string") {
      const items1 = [];
      items1[0] = expoConfig2.scheme;
      items = items1;
    }
  }
  const concat = items.concat;
  if (!android) {
    items2 = [];
  } else {
    const _Array2 = Array;
    const scheme1 = android.scheme;
    if (Array.isArray(android.scheme)) {
      items2 = scheme1.filter(function validate() { /* body not rendered: F8862 */ });
    } else if (typeof scheme1 === "string") {
      const items3 = [];
      items3[0] = android.scheme;
      items2 = items3;
    }
  }
  return concat(items2);
}
