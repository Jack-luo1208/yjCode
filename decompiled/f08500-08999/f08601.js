function reload() {
  if (typeof globalThis.expo !== "undefined") {
    const _globalThis2 = globalThis;
    if ("reloadAppAsync" in globalThis.expo) {
      const _globalThis = globalThis;
      expo.reloadAppAsync("");
    }
  }
  const tmp2 = closure_1_1;
  if (typeof closure_1_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp1 = new tmp("Cannot call \"location.reload()\".", tmp2, tmp, this);
  tmp1.name = "NotSupportedError";
  throw tmp1;
}
