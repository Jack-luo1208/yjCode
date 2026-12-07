function f408(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  try {
    closure_0 = global;
  } catch (e) {
    let obj2;
    let tmp11;
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F4109 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(dependencyMap[0]);
    closure_129_0 = _module;
    closure_129_1 = undefined;
    if (!_module) {
      const obj1 = {};
      closure_129_1 = obj1;
      if (_module) {
        const _Object3 = Object;
        const keys = Object.keys(_module);
        const item = keys.forEach(function() { /* body not rendered: F8360 */ });
      }
      obj1.default = _module;
      obj2 = obj1;
    } else {
      obj2 = _module;
    }
    closure_1 = require(dependencyMap[1]);
    const _module1 = require(dependencyMap[2]);
    if (!_module1) {
      const obj10 = { default: null };
      obj10.default = _module1;
      tmp11 = obj10;
    } else {
      tmp11 = _module1;
    }
    function configureNext() { /* body not rendered: F4107 */ }
    closure_2 = tmp11;
    function setLayoutAnimationEnabled() { /* body not rendered: F4106 */ }
    function createLayoutAnimation() { /* body not rendered: F4108 */ }
    closure_3 = require(dependencyMap[3]).default;
    closure_4 = obj2.isLayoutAnimationEnabled();
    const obj11 = { easeInEaseOut: null, linear: null, spring: null };
    const obj12 = { duration: 300, create: null, update: null, delete: null };
    obj12.create = { type: "easeInEaseOut", property: "opacity" };
    obj12.update = { type: "easeInEaseOut" };
    obj12.delete = { type: "easeInEaseOut", property: "opacity" };
    obj11.easeInEaseOut = obj12;
    const obj13 = { duration: 500, create: null, update: null, delete: null };
    obj13.create = { type: "linear", property: "opacity" };
    obj13.update = { type: "linear" };
    obj13.delete = { type: "linear", property: "opacity" };
    obj11.linear = obj13;
    const obj14 = { duration: 700, create: null, update: null, delete: null };
    obj14.create = { type: "linear", property: "opacity" };
    obj14.update = { type: "spring", springDamping: 0.4 };
    obj14.delete = { type: "linear", property: "opacity" };
    obj11.spring = obj14;
    const obj15 = { configureNext: null, create: null, Types: null, Properties: null, checkConfig: null, Presets: null, easeInEaseOut: null, linear: null, spring: null, setEnabled: null };
    obj15.configureNext = configureNext;
    obj15.create = createLayoutAnimation;
    const _Object4 = Object;
    obj15.Types = Object.freeze({ spring: "spring", linear: "linear", easeInEaseOut: "easeInEaseOut", easeIn: "easeIn", easeOut: "easeOut", keyboard: "keyboard" });
    const _Object5 = Object;
    obj15.Properties = Object.freeze({ opacity: "opacity", scaleX: "scaleX", scaleY: "scaleY", scaleXY: "scaleXY" });
    obj15.checkConfig = function checkConfig() { /* body not rendered: F4110 */ };
    obj15.Presets = obj11;
    obj15.easeInEaseOut = configureNext.bind(null, obj11.easeInEaseOut);
    obj15.linear = configureNext.bind(null, obj11.linear);
    obj15.spring = configureNext.bind(null, obj11.spring);
    obj15.setEnabled = setLayoutAnimationEnabled;
    closure_5 = obj15;
  }
}
