function nonPromiseMethodWrapper() {
  const applyResult = HermesBuiltin.apply(0);
  let tmp2 = null;
  if (applyResult.length > 0) {
    tmp2 = applyResult[applyResult.length - 1];
  }
  let tmp3 = null;
  if (applyResult.length > 1) {
    tmp3 = applyResult[applyResult.length - 2];
  }
  if (typeof tmp3 === "function") {
    closure_2_2(typeof tmp2 === "function", "Cannot have a non-function arg after a function arg.");
  }
  let tmp5 = null;
  if (typeof tmp2 === "function") {
    tmp5 = tmp2;
  }
  let tmp6 = null;
  if (typeof tmp3 === "function") {
    tmp6 = tmp3;
  }
  const substr = applyResult.slice(0, applyResult.length - (tmp4 + (typeof tmp3 === "function")));
  if (closure_1_2 >= "sync") {
    return closure_2_1.callNativeSyncHook(closure_1_0, closure_1_1, substr, tmp6, tmp5);
  } else {
    closure_2_1.enqueueNativeCall(closure_1_0, closure_1_1, substr, tmp6, tmp5);
  }
}
