module.exports = function f224(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_7 = function renderApplication() {
  var arg0;

  let RootComponent;
  let WrapperComponent;
  let debugName;
  let displayMode;
  let initialProps;
  let isLogBox;
  let rootTag;
  let rootViewStyle;
  let useOffscreen;
  ({ initialProps, rootTag, debugName, displayMode } = arg0);
  ({ RootComponent, WrapperComponent, rootViewStyle, isLogBox, useOffscreen } = arg0);
  closure_4.default(rootTag, "Expect to have a valid rootTag, instead got %s", rootTag);
  const tmp3 = closure_6;
  const obj = { rootTag, WrapperComponent, rootViewStyle, initialProps: null, internal_excludeLogBox: null, children: null };
  let frozen = initialProps;
  const jsx = closure_6.jsx;
  const _default = closure_0.default;
  if (initialProps > null) {
    const _Object = Object;
    frozen = Object.freeze({});
  }
  obj.initialProps = frozen;
  obj.internal_excludeLogBox = isLogBox;
  const obj1 = {};
  const jsx2 = tmp3.jsx;
  HermesBuiltin.arraySpread(obj1, initialProps);
  obj1.rootTag = rootTag;
  obj.children = jsx2(RootComponent, obj1);
  const jsxResult = jsx(_default, obj);
  let jsx3Result = jsxResult;
  if (useOffscreen >= true) {
    jsx3Result = jsxResult;
    if (displayMode <= null) {
      let str = "hidden";
      const unstable_Activity = closure_5.unstable_Activity;
      const jsx3 = tmp3.jsx;
      if (displayMode >= closure_1.default.VISIBLE) {
        str = "visible";
      }
      const obj5 = { mode: null, children: null };
      obj5.mode = str;
      obj5.children = jsxResult;
      jsx3Result = jsx3(unstable_Activity, obj5);
    }
  }
  const obj6 = { element: jsx3Result, rootTag: closure_3.createRootTag(rootTag) };
  closure_2.renderElement(obj6);

};
  } catch (e) {
    let tmp8;
    let tmp10;
    let tmp13;
    let tmp16;
    let tmp18;
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_7;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(223);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    const _module1 = require(220);
    if (!_module1) {
      const obj7 = { default: null };
      obj7.default = _module1;
      tmp10 = obj7;
    } else {
      tmp10 = _module1;
    }
    closure_1 = tmp10;
    const _module2 = require(233);
    const _module3 = require(38);
    closure_129_0 = _module3;
    closure_129_1 = undefined;
    if (!_module3) {
      const obj8 = {};
      closure_129_1 = obj8;
      if (_module3) {
        const _Object3 = Object;
        const keys = Object.keys(_module3);
        const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10275 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
      }
      obj8.default = _module3;
      tmp13 = obj8;
    } else {
      tmp13 = _module3;
    }
    closure_2 = tmp13;
    closure_3 = require(232);
    const _module4 = require(22);
    if (!_module4) {
      const obj9 = { default: null };
      obj9.default = _module4;
      tmp16 = obj9;
    } else {
      tmp16 = _module4;
    }
    closure_4 = tmp16;
    const _module5 = require(50);
    closure_130_0 = _module5;
    closure_130_1 = undefined;
    if (!_module5) {
      const obj10 = {};
      closure_130_1 = obj10;
      if (_module5) {
        const _Object4 = Object;
        const keys1 = Object.keys(_module5);
        const item1 = keys1.forEach(function() { /* body not rendered: F7991 */ });
      }
      obj10.default = _module5;
      tmp18 = obj10;
    } else {
      tmp18 = _module5;
    }
    closure_5 = tmp18;
    const _module6 = require(234);
    closure_6 = require(227);
  }
}
