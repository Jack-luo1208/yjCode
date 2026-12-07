function SystemInfo() {
  const expoConfig = closure_1_4().default.expoConfig;
  let str;
  if (expoConfig != null) {
    str = expoConfig.sdkVersion;
  }
  if (!str) {
    str = "Unknown";
  }
  let combined = null;
  if (closure_1_0.HermesInternal) {
    const _HermesInternal = closure_1_0.HermesInternal;
    let runtimeProperties;
    if (_HermesInternal != null) {
      const getRuntimeProperties = _HermesInternal.getRuntimeProperties;
      if (getRuntimeProperties != null) {
        runtimeProperties = getRuntimeProperties();
      }
    }
    if (runtimeProperties > null) {
      runtimeProperties = {};
    }
    const prop = runtimeProperties["OSS Release Version"];
    combined = null;
    if (runtimeProperties) {
      combined = prop;
      if (tmp3) {
        const _HermesInternal2 = HermesInternal;
        combined = "" + prop + " (shermes)";
      }
    }
  }
  const jsxs = closure_1_3().jsxs;
  const obj1 = { testID: "sitemap-system-info", style: { gap: 8, marginTop: 16 }, children: null };
  const View = closure_1_6().View;
  const items = [, ];
  const obj7 = { style: closure_1_27.systemInfoTitle, children: "System Information" };
  items[0] = closure_1_3().jsx(closure_1_6().Text, obj7);
  const jsxs2 = closure_1_3().jsxs;
  const obj8 = { style: closure_1_27.systemInfoContainer, children: null };
  const View2 = closure_1_6().View;
  const tmp4 = closure_1_26;
  const items1 = [, , , ];
  items1[0] = closure_1_3().jsx(closure_1_26, { right: "production", children: "Mode" });
  items1[1] = closure_1_3().jsx(closure_1_26, { right: str, children: "Expo SDK" });
  let jsxResult = combined;
  if (jsxResult) {
    const obj9 = { right: null, children: "Hermes version" };
    obj9.right = combined;
    jsxResult = closure_1_3().jsx(tmp4, obj9);
  }
  items1[2] = jsxResult;
  let jsxResult1 = origin;
  if (jsxResult1) {
    const obj10 = { right: null, children: "Location origin" };
    obj10.right = origin;
    jsxResult1 = closure_1_3().jsx(tmp4, obj10);
  }
  items1[3] = jsxResult1;
  obj8.children = items1;
  items[1] = jsxs2(View2, obj8);
  obj1.children = items;
  return jsxs(View, obj1);
}
