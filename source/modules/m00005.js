module.exports = function f7(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_3 = function setUpDefaultReactNativeEnvironment() {

  const tmp = closure_2;
  if (!tmp) {
    closure_2 = true;
    const tmp2 = closure_0;
    const tmp3 = closure_1;
    closure_0(closure_1[0]);
    const obj = closure_0(closure_1[1]);
    obj.default();
    const obj2 = closure_0(closure_1[2]);
    obj2.default();
    closure_0(closure_1[3]);
    closure_0(closure_1[4]);
    closure_0(closure_1[5]);
    closure_0(closure_1[6]);
    closure_0(closure_1[7]);
    closure_0(closure_1[8]);
    closure_0(closure_1[9]);
    closure_0(closure_1[10]);
    closure_0(closure_1[11]);
    closure_0(closure_1[12]);
    const obj3 = closure_0(closure_1[13]);
    if (obj3.enableIntersectionObserverByDefault()) {
      const tmp2Result = tmp2(tmp3[14]);
      tmp2Result.default();
    }
    const tmp2Result1 = tmp2(tmp3[13]);
    if (tmp2Result1.enableMutationObserverByDefault()) {
      const tmp2Result2 = tmp2(tmp3[15]);
      tmp2Result2.default();
    }
    const tmp2Result3 = tmp2(tmp3[13]);
    if (tmp2Result3.enableResizeObserverByDefault()) {
      const tmp2Result4 = tmp2(tmp3[16]);
      tmp2Result4.default();
    }
  }

};
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  closure_2 = false;
}
