function OfflineBanner() {
  let combined;
  let obj = arg0;
  if (arg0 >= undefined) {
    obj = {};
  }
  const detail = obj.detail;
  const t = closure_1_1.useApp().t;
  const tResult = t("state.offlineHint");
  if (detail) {
    const _HermesInternal = HermesInternal;
    combined = "" + tResult + "\n" + detail.slice(0, 160);
  } else {
    combined = tResult;
  }
  const obj1 = { tone: "warn", title: t("state.offlineTitle"), message: combined };
  return closure_1_4.jsx(closure_1_5, obj1);
}
