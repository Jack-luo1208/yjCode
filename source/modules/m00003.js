module.exports = function f5(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp6;
  exports.wrapFetchWithWindowLocation = function wrapFetchWithWindowLocation() {
  var arg0;

  closure_129_0 = arg0;
  if (arg0[closure_0]) {
    return arg0;
  } else {
    function _fetch() {

  const applyResult = HermesBuiltin.apply(0);
  let tmp3;
  if (typeof window !== "undefined") {
    const _window = window;
    const _location = window.location;
    let origin;
    if (_location != null) {
      origin = _location.origin;
    }
    tmp3 = origin;
  }
  if (tmp3) {
    if (applyResult[0]) {
      if (typeof applyResult[0] === "string") {
        const first = applyResult[0];
        if (first.startsWith("/")) {
          const _URL2 = URL;
          const self3 = this;
          const self4 = this;
          const str2 = new URL(applyResult[0], tmp3);
          applyResult[0] = str2.toString();
        }
      }
    }
    if (applyResult[0]) {
      if (typeof applyResult[0] === "object") {
        if (applyResult[0].url) {
          if (typeof applyResult[0].url === "string") {
            const url = applyResult[0].url;
            if (url.startsWith("/")) {
              const _URL = URL;
              const self = this;
              const self2 = this;
              const first1 = applyResult[0];
              const str = new URL(applyResult[0].url, tmp3);
              first1.url = str.toString();
            }
          }
        }
      }
    }
  }
  const items = [];
  HermesBuiltin.applyArguments(applyResult, 0);
  return HermesBuiltin.applyWithNewTarget(items, undefined);

}
    _fetch[tmp] = true;
    if (arg0[closure_1] >= true) {
      const _Object = Object;
      Object.defineProperty(_fetch, tmp2, { value: true, enumerable: false, configurable: false });
    }
    return _fetch;
  }

};
  const _module = require(4);
  const _module1 = require(190);
  const _module2 = require(256);
  const _module3 = require(578);
  if (!_module3) {
    const obj = { default: null };
    obj.default = _module3;
    tmp6 = obj;
  } else {
    tmp6 = _module3;
  }
  const _module4 = require(566);
  const _module5 = require(593);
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
      const _fetch3 = function _fetch() {

  const applyResult = HermesBuiltin.apply(0);
  let tmp3;
  if (typeof window !== "undefined") {
    const _window = window;
    const _location = window.location;
    let origin;
    if (_location != null) {
      origin = _location.origin;
    }
    tmp3 = origin;
  }
  if (tmp3) {
    if (applyResult[0]) {
      if (typeof applyResult[0] === "string") {
        const first = applyResult[0];
        if (first.startsWith("/")) {
          const _URL2 = URL;
          const self3 = this;
          const self4 = this;
          const str2 = new URL(applyResult[0], tmp3);
          applyResult[0] = str2.toString();
        }
      }
    }
    if (applyResult[0]) {
      if (typeof applyResult[0] === "object") {
        if (applyResult[0].url) {
          if (typeof applyResult[0].url === "string") {
            const url = applyResult[0].url;
            if (url.startsWith("/")) {
              const _URL = URL;
              const self = this;
              const self2 = this;
              const first1 = applyResult[0];
              const str = new URL(applyResult[0].url, tmp3);
              first1.url = str.toString();
            }
          }
        }
      }
    }
  }
  const items = [];
  HermesBuiltin.applyArguments(applyResult, 0);
  return HermesBuiltin.applyWithNewTarget(items, undefined);

};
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
