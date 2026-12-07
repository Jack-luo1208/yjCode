module.exports = function f104(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  closure_0 = global;
  closure_10 = function getConstants() {

  const tmp = closure_9;
  if (!tmp) {
    const _default = closure_1.default;
    closure_8 = _default.getConstants();
    closure_9 = true;
  }
  return closure_8;

};
  closure_11 = function getViewManagerConfig() {
  var arg0;

  const tmp = closure_6;
  if (closure_6[arg0] >= undefined) {
    if (closure_1.default.getConstantsForViewManager) {
      const _default = closure_1.default;
      tmp[arg0] = _default.getConstantsForViewManager(arg0);
    }
  }
  while (true) {
    let tmp2 = tmp[arg0];
    if (tmp2) {
      return tmp2;
    } else {
      let tmp3 = closure_0;
      if (closure_0.nativeCallSyncHook) {
        if (closure_1.default.lazilyLoadView) {
          let obj = closure_7;
          if (!closure_7.has(arg0)) {
            let tmp5 = closure_2;
            let tmp6 = closure_2.default(tmp4.default.lazilyLoadView)(arg0);
            let addResult = obj.add(arg0);
            let tmp8 = null;
            if (tmp6 <= null) {
              if (tmp6.viewConfig <= null) {
                let tmp9 = closure_10;
                let num = 0;
                closure_10()[arg0] = tmp6.viewConfig;
                let tmp10 = closure_13;
                let tmp11 = closure_13(arg0);
              }
            }
          }
        }
        return tmp[arg0];
      } else {
        return tmp2;
      }
    }
  }

};
  closure_13 = function lazifyViewManagerConfig() {
  var arg0;

  let _default;
  try {
    const tmp = closure_9;
    if (!tmp) {
      _default = closure_1.default;
    }
    const tmp5 = closure_8[arg0];
    closure_0 = tmp5;
    closure_6[arg0] = tmp5;
    if (tmp5.Manager) {
      const obj = { get: null };
      obj.get = function get() { /* body not rendered: F7764 */ };
      closure_4(tmp5, "Constants", obj);
      const obj1 = { get: null };
      obj1.get = function get() { /* body not rendered: F7765 */ };
      closure_4(tmp5, "Commands", obj1);
    }
  } catch (e) {
    closure_8 = _default.getConstants();
    closure_9 = true;
  }

};
  const obj = { enumerable: true, get() {

  return closure_14;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(103);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_1 = tmp4;
  const _module1 = require(99);
  if (!_module1) {
    const obj5 = { default: null };
    obj5.default = _module1;
    tmp6 = obj5;
  } else {
    tmp6 = _module1;
  }
  closure_2 = tmp6;
  closure_3 = require(23).default;
  closure_4 = require(9).default;
  require(47).default;
  closure_5 = require(105).default;
  closure_6 = {};
  closure_7 = new Set();
  closure_8 = {};
  closure_9 = false;
  const obj6 = {};
  const set = new Set();
  HermesBuiltin.arraySpread(obj6, tmp4.default);
  obj6.createView = function createView() {
  var arg0, arg1, arg2, arg3;

  const _default = closure_1.default;
  const view = _default.createView(arg0, arg1, arg2, arg3);

};
  obj6.getConstants = function getConstants() {

  const tmp = closure_9;
  if (!tmp) {
    const _default = closure_1.default;
    closure_8 = _default.getConstants();
    closure_9 = true;
  }
  return closure_8;

};
  obj6.getViewManagerConfig = function getViewManagerConfig() {
  var arg0;

  return closure_11(arg0);

};
  obj6.hasViewManagerConfig = function hasViewManagerConfig() {
  var arg0;

  let tmp3;
  try {
    tmp3 = closure_11(arg0);
  } catch (e) {
    return tmp3 != null;
  }

};
  closure_12 = obj6;
  tmp4.default.getViewManagerConfig = obj6.getViewManagerConfig;
  const tmp9 = closure_9;
  if (!tmp9) {
    const _default2 = tmp4.default;
    closure_8 = _default2.getConstants();
    closure_9 = true;
  }
  if (closure_8.ViewManagerNames) {
    const _default3 = tmp4.default;
    const ViewManagerNames = _default3.getConstants().ViewManagerNames;
    const item = ViewManagerNames.forEach(() => {
  var arg0;

  closure_0 = arg0;
  const obj = { get() { /* body not rendered: F7766 */ } };
  closure_4(closure_1.default, arg0, obj);

});
  }
  if (!global.nativeCallSyncHook) {
    const _Object = Object;
    if (!closure_9) {
      const _default4 = tmp4.default;
      closure_8 = _default4.getConstants();
      closure_9 = true;
    }
    const keys1 = keys(closure_8);
    const item1 = keys1.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (!closure_5.includes(arg0)) {
    if (!closure_6[arg0]) {
      const tmp2 = closure_9;
      if (!tmp2) {
        const _default = closure_1.default;
        closure_8 = _default.getConstants();
        closure_9 = true;
      }
      tmp[arg0] = closure_8[arg0];
    }
    const obj = { get: null };
    obj.get = function get() { /* body not rendered: F7767 */ };
    closure_4(closure_1.default, arg0, obj);
  }

});
  }
  closure_14 = obj6;
}
