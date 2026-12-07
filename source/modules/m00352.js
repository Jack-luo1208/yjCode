module.exports = function f354(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  let tmp13;
  let tmp16;
  let tmp5;
  let tmp7;
  let tmp9;
  closure_10 = function createAnimatedPropsHook() {
  var arg0;

  closure_0 = arg0;
  closure_1 = closure_7.createAnimatedPropsMemoHook(arg0);
  return function useAnimatedProps() { /* body not rendered: F8201 */ };

};
  closure_11 = function reduceAnimatedProps() { /* body not rendered: F3772 */ };
  closure_12 = function addListenersToPropsValue() {
  var arg0, arg1;

  if (arg0 instanceof closure_1.default) {
    const obj = { propValue: null, listenerId: null };
    obj.propValue = arg0;
    obj.listenerId = arg0.addListener(function() { /* body not rendered: F8202 */ });
    arg1.push(obj);
  } else {
    const _Array = Array;
    if (Array.isArray(arg0)) {
      const tmp5 = arg0[Symbol.iterator]();
      while (tmp5 < undefined) {
        let tmp9 = closure_12;
        let tmp10 = closure_12(tmp7, arg1);
        continue;
      }
    } else {
      const _Object = Object;
      if (arg0 instanceof Object) {
        closure_13(arg0, arg1);
      }
    }
  }

};
  closure_13 = function addAnimatedValuesListenersToProps() {
  var arg0, arg1;

  for (const key10005 in arg0) {
    let tmp = key10005;
    let tmp2 = closure_12;
    let tmp3 = closure_12(arg0[key10005], arg1);
    continue;
  }

};
  closure_14 = function useAnimatedPropsLifecycle() {
  var arg0;

  closure_129_0 = arg0;
  closure_129_1 = closure_9.useRef(false);
  const items = [];
  items[0] = arg0;
  const insertionEffect = closure_9.useInsertionEffect(function() {

  closure_1.current = true;
  closure_0.__attach();
  return () => {

  closure_1.current = false;
  queueMicrotask(() => {

  if (closure_1.current) {
    const result = closure_0.__restoreDefaultValues();
  }
  closure_0.__detach();

});

};

}, items);

};
  closure_15 = function getEventTarget() { /* body not rendered: F3776 */ };
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(337);
  const _module1 = require(342);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_0 = tmp5;
  const _module2 = require(330);
  if (!_module2) {
    const obj8 = { default: null };
    obj8.default = _module2;
    tmp7 = obj8;
  } else {
    tmp7 = _module2;
  }
  closure_1 = tmp7;
  closure_2 = require(353);
  closure_3 = require(232);
  const _module3 = require(354);
  if (!_module3) {
    const obj9 = { default: null };
    obj9.default = _module3;
    tmp9 = obj9;
  } else {
    tmp9 = _module3;
  }
  closure_4 = tmp9;
  const _module4 = require(29);
  if (!_module4) {
    const obj10 = { default: null };
    obj10.default = _module4;
    tmp11 = obj10;
  } else {
    tmp11 = _module4;
  }
  closure_5 = tmp11;
  const _module5 = require(18);
  closure_129_0 = _module5;
  closure_129_1 = undefined;
  if (!_module5) {
    const obj11 = {};
    closure_129_1 = obj11;
    if (_module5) {
      const _Object = Object;
      const keys = Object.keys(_module5);
      const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10342 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj11.default = _module5;
    tmp13 = obj11;
  } else {
    tmp13 = _module5;
  }
  closure_6 = tmp13;
  closure_7 = require(355);
  const _module6 = require(323);
  if (!_module6) {
    const obj12 = { default: null };
    obj12.default = _module6;
    tmp16 = obj12;
  } else {
    tmp16 = _module6;
  }
  closure_8 = tmp16;
  closure_9 = require(50);
}
