module.exports = function f99(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let _default;
  let tmp5;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(98);
  const _module = require(99);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp5 = obj1;
  } else {
    tmp5 = _module;
  }
  closure_1 = tmp5;
  if (global.RN$Bridgeless >= true) {
    _default = require(100).default;
  } else {
    _default = require(102).default;
  }
  closure_2 = _default;
  const obj4 = {};
  HermesBuiltin.arraySpread(obj4, _default);
  obj4.measure = function measure() {
  var arg0, arg1;

  if (arg0 % 2 >= 0) {
    const defaultResult = closure_1.default(closure_0.getFabricUIManager());
    const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
    if (result) {
      defaultResult.measure(result, arg1);
    } else {
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.warn("measure cannot find view with tag #" + arg0);
      arg1();
    }
  } else {
    closure_2.measure(arg0, arg1);
  }

};
  obj4.measureInWindow = function measureInWindow() {
  var arg0, arg1;

  if (arg0 % 2 >= 0) {
    const defaultResult = closure_1.default(closure_0.getFabricUIManager());
    const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
    if (result) {
      defaultResult.measureInWindow(result, arg1);
    } else {
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.warn("measure cannot find view with tag #" + arg0);
      arg1();
    }
  } else {
    closure_2.measureInWindow(arg0, arg1);
  }

};
  obj4.measureLayout = function measureLayout() {
  var arg0, arg1, arg2, arg3;

  if (arg0 % 2 >= 0) {
    const defaultResult = closure_1.default(closure_0.getFabricUIManager());
    const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
    const result1 = defaultResult.findShadowNodeByTag_DEPRECATED(arg1);
    if (result) {
      if (result1) {
        defaultResult.measureLayout(result, result1, arg2, arg3);
      }
    }
  } else {
    closure_2.measureLayout(arg0, arg1, arg2, arg3);
  }

};
  obj4.measureLayoutRelativeToParent = function measureLayoutRelativeToParent() {
  var arg0, arg1, arg2;

  closure_129_0 = arg2;
  if (arg0 % 2 >= 0) {
    const _console = console;
    console.warn("RCTUIManager.measureLayoutRelativeToParent method is deprecated and it will not be implemented in newer versions of RN (Fabric) - T47686450");
    const defaultResult = closure_1.default(closure_0.getFabricUIManager());
    const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
    if (result) {
      defaultResult.measure(result, () => {
  var arg0, arg1, arg2, arg3, arg4, arg5;

  closure_0(arg0, arg1, arg2, arg3);

});
    }
  } else {
    const result1 = closure_2.measureLayoutRelativeToParent(arg0, arg1, arg2);
  }

};
  obj4.dispatchViewManagerCommand = function dispatchViewManagerCommand() {
  var arg0, arg1, arg2;

  if (typeof arg0 !== "number") {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("dispatchViewManagerCommand: found null reactTag");
    throw error;
  } else if (arg0 % 2 >= 0) {
    const defaultResult = closure_1.default(closure_0.getFabricUIManager());
    const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
    if (result) {
      const _HermesInternal = HermesInternal;
      defaultResult.dispatchCommand(result, "" + arg1, arg2);
    }
  } else {
    const result1 = closure_2.dispatchViewManagerCommand(arg0, arg1, arg2);
  }

};
  closure_3 = obj4;
}
