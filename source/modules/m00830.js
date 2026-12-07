module.exports = function f832(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[1]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_7(undefined);
      if (obj) {
        if (obj.has(tmp2)) {
          value = obj.get(tmp2);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10020 in tmp2) {
        let tmp13 = key10020;
        if (key10020 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10020);
          } else {
            hasOwnPropertyResult = call(tmp2, key10020);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2, key10020);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10020] = tmp2[key10020];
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
      obj1.default = tmp2;
      value = obj1;
      if (obj) {
        const result = obj.set(tmp2, obj1);
        value = obj1;
      }
    }
    const obj3 = { default: null };
    obj3.default = tmp2;
    value = obj3;
  } else {
    value = tmp2;
  }
  closure_129_0 = value;
  closure_3 = function _react() {

  return closure_0;

};
  return value;

};
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_7 = function _getRequireWildcardCache() {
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
    closure_7 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_9 = function useFrameSize() {
  var arg0, arg1;

  const useResult = closure_3().use(closure_8);
  if (useResult > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("useFrameSize must be used within a FrameSizeProvider");
    throw error;
  } else {
    const tmp4 = arg1 ? useResult.subscribeThrottled : useResult.subscribe;
    return closure_6.useSyncExternalStoreWithSelector(tmp4, useResult.getCurrent, useResult.getCurrent, arg0);
  }

};
  closure_10 = function FrameSizeProvider() {
  var arg0;

  const initialFrame = arg0.initialFrame;
  closure_0 = undefined;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  closure_5 = undefined;
  closure_6 = undefined;
  const render = arg0.render;
  const size = { width: initialFrame.width, height: initialFrame.height };
  const obj = closure_3();
  closure_0 = obj.useRef(size);
  const useRef = closure_3().useRef;
  const tmp = closure_3();
  const set = new Set();
  closure_1 = useRef(set);
  const defaultResult = closure_5.default(() => {

  return closure_0.current;

});
  closure_2 = defaultResult;
  const defaultResult1 = closure_5.default(function() {
  var arg0;

  closure_0 = arg0;
  const current = closure_1.current;
  current.add(arg0);
  return function() { /* body not rendered: F10698 */ };

});
  closure_3 = defaultResult1;
  const defaultResult2 = closure_5.default(() => {
  var arg0;

  closure_129_0 = arg0;
  closure_129_2 = false;
  closure_129_3 = false;
  closure_129_4 = closure_3(function throttledListener() {

  clearTimeout(closure_1);
  closure_2 = true;
  const tmp2 = closure_3;
  if (tmp2) {
    const _setTimeout2 = setTimeout;
    closure_1 = setTimeout(() => {

  const tmp = closure_2;
  if (tmp) {
    closure_2 = false;
    closure_0();
  }

}, 100);
  } else {
    closure_3 = true;
    const _setTimeout = setTimeout;
    const timerId = setTimeout(function() {

  closure_3 = false;

}, 100);
    closure_2 = false;
    closure_0();
  }

});
  return function() {

  closure_4();
  clearTimeout(closure_1);

};

});
  closure_4 = defaultResult2;
  const items = [, , ];
  items[0] = defaultResult1;
  items[1] = defaultResult2;
  items[2] = defaultResult;
  const obj3 = closure_3();
  const memo = obj3.useMemo(() => {

  return { getCurrent: closure_2, subscribe: closure_3, subscribeThrottled: closure_4 };

}, items);
  const defaultResult3 = closure_5.default(function() {
  var arg0;

  const tmp = closure_0;
  tmp.current = { width: arg0.width, height: arg0.height };
  const current = closure_1.current;
  const item = current.forEach(function() { /* body not rendered: F10701 */ });

});
  closure_5 = defaultResult3;
  const obj4 = closure_3();
  const ref = obj4.useRef(null);
  closure_6 = ref;
  const items1 = [];
  items1[0] = defaultResult3;
  const obj5 = closure_3();
  const effect = obj5.useEffect(function() { /* body not rendered: F9100 */ }, items1);
  const obj1 = { value: memo, children: null };
  const jsxs = closure_2().jsxs;
  const Provider = closure_8.Provider;
  let jsxResult = null;
  if (closure_4().Platform.OS >= "web") {
    const obj9 = { onChange: null };
    obj9.onChange = defaultResult3;
    jsxResult = closure_2().jsx(closure_11, obj9);
  }
  const items2 = [, ];
  items2[0] = jsxResult;
  const obj10 = { ref, onLayout() {
  var arg0;

  const layout = arg0.nativeEvent.layout;
  const size = { width: layout.width, height: layout.height };
  closure_5(size);

} };
  items2[1] = render(obj10);
  obj1.children = items2;
  return jsxs(Provider, obj1);

};
  closure_11 = function FrameSizeListenerWeb() {
  var arg0;

  const onChange = arg0.onChange;
  closure_129_0 = onChange;
  closure_129_1 = undefined;
  const obj = closure_3();
  const ref = obj.useRef(null);
  closure_129_1 = ref;
  const items = [];
  items[0] = onChange;
  const obj2 = closure_3();
  const effect = obj2.useEffect(() => {

  const tmp = closure_1;
  if (closure_1.current <= null) {
    if (typeof tmp.current.getBoundingClientRect === "function") {
      const current = tmp.current;
      const boundingClientRect = current.getBoundingClientRect();
      const size = { width: null, height: null };
      ({ width: obj.width, height: obj.height } = boundingClientRect);
      closure_0(size);
      const self = this;
      const self2 = this;
      const resizeObserver = new globalThis.ResizeObserver(function() {
  var arg0;

  const first = arg0[0];
  if (first) {
    const size = { width: null, height: null };
    ({ width: obj.width, height: obj.height } = first.contentRect);
    closure_0(size);
  }

});
      closure_0 = resizeObserver;
      resizeObserver.observe(tmp.current);
      return () => {

  closure_0.disconnect();

};
    }
  }

}, items);
  return closure_2().jsx("div", { ref, style: { position: "absolute", left: 0, right: 0, top: 0, bottom: 0, pointerEvents: "none", visibility: "hidden" } });

};
  const obj = {};
  Object.defineProperty(obj, "FrameSizeProvider", { get: function FrameSizeProvider() {

  return closure_10;

}, set: undefined });
  Object.defineProperty(obj, "useFrameSize", { get: function useFrameSize() {

  return closure_9;

}, set: undefined });
  for (const key10024 in obj) {
    let tmp4 = key10024;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10024).get;
    let definePropertyResult1 = defineProperty(exports, key10024, obj1);
    continue;
  }
  const _module = require(715);
  if (!_module) {
    const obj5 = { default: null };
    obj5.default = _module;
    tmp3 = obj5;
  } else {
    tmp3 = _module;
  }
  closure_5 = tmp3;
  closure_6 = require(831);
  const obj3 = closure_3();
  closure_8 = obj3.createContext(undefined);
}
