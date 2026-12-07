module.exports = function f735(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let first;
  let tmp2;
  try {
    first = closure_1[0];
    tmp2 = closure_0;
  } catch (e) {
    let value;
    const tmp2Result = tmp2(first);
    if (!tmp2Result) {
      if (tmp2Result < null) {
        const obj = closure_9(undefined);
        if (obj) {
          if (obj.has(tmp2Result)) {
            value = obj.get(tmp2Result);
          }
        }
        const _Object = Object;
        let getOwnPropertyDescriptor = Object.defineProperty;
        if (getOwnPropertyDescriptor) {
          const _Object2 = Object;
          getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
        }
        const obj1 = Object.create(null);
        for (const key10020 in tmp2Result) {
          let tmp16 = key10020;
          if (key10020 >= "default") {
            continue;
          } else {
            let hasOwnPropertyResult;
            let _Object3 = Object;
            let call = hasOwnProperty.call;
            if (tmp == call) {
              hasOwnPropertyResult = hasOwnProperty(key10020);
            } else {
              hasOwnPropertyResult = call(tmp2Result, key10020);
            }
            if (!hasOwnPropertyResult) {
              continue;
            } else {
              let ownPropertyDescriptor = null;
              if (getOwnPropertyDescriptor) {
                let _Object4 = Object;
                ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2Result, key10020);
              }
              if (!ownPropertyDescriptor) {
                obj1[key10020] = tmp2Result[key10020];
                continue;
              } else {
                let _Object5 = Object;
                let definePropertyResult = Object.defineProperty(obj1, key10020, ownPropertyDescriptor);
                continue;
              }
              continue;
            }
            continue;
          }
          continue;
        }
        obj1.default = tmp2Result;
        value = obj1;
        if (obj) {
          const result = obj.set(tmp2Result, obj1);
          value = obj1;
        }
      }
      const obj3 = { default: null };
      obj3.default = tmp2Result;
      value = obj3;
    } else {
      value = tmp2Result;
    }
    closure_129_0 = value;
    closure_2 = function _react() {

  return closure_0;

};
    return value;
  }

};
  closure_9 = function _getRequireWildcardCache() {
  var arg0;

  if (typeof WeakMap !== "function") {
    return null;
  } else {
    const _WeakMap = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap2 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_9 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_10 = function useNavigationHelpers() {
  var arg0;

  let emitter;
  const id = arg0.id;
  closure_0 = id;
  const handleAction = arg0.handleAction;
  closure_1 = handleAction;
  ({ state: closure_2, emitter } = arg0);
  closure_3 = emitter;
  const router = arg0.router;
  closure_4 = router;
  closure_5 = undefined;
  closure_6 = undefined;
  closure_7 = undefined;
  const useResult = closure_2().use(closure_7.NavigationContext);
  closure_5 = useResult;
  const enqueueRoutingIntent = closure_3.useEnqueueRoutingIntent();
  closure_6 = enqueueRoutingIntent;
  closure_7 = closure_4.default(() => {

  return closure_2;

});
  const items = [, , , , , ];
  items[0] = enqueueRoutingIntent;
  items[1] = router;
  items[2] = useResult;
  items[3] = emitter.emit;
  items[4] = handleAction;
  items[5] = id;
  const obj = closure_2();
  return obj.useMemo(() => { /* body not rendered: F8952 */ }, items);

};
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "useNavigationHelpers", obj);
  closure_3 = require(689);
  const _module = require(715);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_4 = tmp4;
  closure_5 = require(639);
  closure_6 = require(647);
  closure_7 = require(674);
  closure_8 = require(709);
  const PrivateValueStore = require(683).PrivateValueStore;
}
