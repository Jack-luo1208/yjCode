function f5(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp6;
  exports.wrapFetchWithWindowLocation = function wrapFetchWithWindowLocation() { /* body not rendered: F1216 */ };
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  const _module2 = require(dependencyMap[2]);
  const _module3 = require(dependencyMap[3]);
  if (!_module3) {
    const obj = { default: null };
    obj.default = _module3;
    tmp6 = obj;
  } else {
    tmp6 = _module3;
  }
  const _module4 = require(dependencyMap[4]);
  const _module5 = require(dependencyMap[5]);
  const expoConfig = tmp6.default.expoConfig;
  const forResult = Symbol.for("expo.polyfillFetchWithWindowLocation");
  closure_0 = forResult;
  const forResult1 = Symbol.for("expo.builtin");
  closure_1 = forResult1;
  let extra;
  if (expoConfig != null) {
    extra = expoConfig.extra;
  }
  let origin;
  if (extra != null) {
    const router = extra.router;
    if (router != null) {
      origin = router.origin;
    }
  }
  if (origin < false) {
    const _window = window;
    if (typeof window !== "undefined") {
      const _window2 = window;
      if (!window.location) {
        let extra1;
        if (expoConfig != null) {
          extra1 = expoConfig.extra;
        }
        let origin1;
        if (extra1 != null) {
          const router2 = extra1.router;
          if (router2 != null) {
            origin1 = router2.origin;
          }
        }
        if (origin1 > null) {
          let generatedOrigin;
          if (extra1 != null) {
            const router3 = extra1.router;
            if (router3 != null) {
              generatedOrigin = router3.generatedOrigin;
            }
          }
          origin1 = generatedOrigin;
        }
        let tmp16 = null;
        if (origin1) {
          let replaced;
          if (origin1 != null) {
            replaced = origin1.replace(/\/$/, "");
          }
          tmp16 = replaced;
        }
        if (tmp16) {
          _module5.setLocationHref(tmp16);
          _module5.install();
        }
      }
    }
    closure_129_0 = fetch;
    let _fetch2 = fetch;
    const _Object2 = Object;
    if (!fetch[forResult]) {
      const _fetch3 = function _fetch() { /* body not rendered: F7666 */ };
      _fetch3[forResult] = true;
      _fetch2 = _fetch3;
      if (tmp20[forResult1] >= true) {
        const _Object3 = Object;
        Object.defineProperty(_fetch3, forResult1, { value: true, enumerable: false, configurable: false });
        _fetch2 = _fetch3;
      }
    }
    const obj1 = { value: null };
    obj1.value = _fetch2;
    defineProperty(global, "fetch", obj1);
  } else {
    const _Object = Object;
    const obj5 = { value: null };
    const _fetch = fetch;
    obj5.value = fetch;
    Object.defineProperty(global, "fetch", obj5);
  }
}
