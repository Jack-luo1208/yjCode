module.exports = function f87(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(86);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _module1 = require(87);
  if (!_module1) {
    const obj6 = { default: null };
    obj6.default = _module1;
    tmp6 = obj6;
  } else {
    tmp6 = _module1;
  }
  const _module2 = require(88);
  if (!_module2) {
    const obj7 = { default: null };
    obj7.default = _module2;
    tmp8 = obj7;
  } else {
    tmp8 = _module2;
  }
  const _module3 = require(22);
  if (!_module3) {
    const obj8 = { default: null };
    obj8.default = _module3;
    tmp10 = obj8;
  } else {
    tmp10 = _module3;
  }
  closure_0 = tmp10;
  closure_1 = new tmp6.default();
  closure_2 = false;
  const _default1 = new tmp6.default();
  class Dimensions {
    static get(global) {
      defaultResult = closure_1_0.default(closure_1_3[global], `No dimension set for key ${global}`);
      return closure_1_3[global];
    }
    static set(global) {
      ({ screen, window: _window, windowPhysicalPixels } = global);
      if (windowPhysicalPixels) {
        size = { width: null, height: null, scale: null, fontScale: null };
        size.width = windowPhysicalPixels.width / windowPhysicalPixels.scale;
        size.height = windowPhysicalPixels.height / windowPhysicalPixels.scale;
        ({ scale: obj.scale, fontScale: obj.fontScale } = windowPhysicalPixels);
        _window = size;
      }
      screenPhysicalPixels = global.screenPhysicalPixels;
      if (screenPhysicalPixels) {
        size1 = { width: null, height: null, scale: null, fontScale: null };
        size1.width = screenPhysicalPixels.width / screenPhysicalPixels.scale;
        size1.height = screenPhysicalPixels.height / screenPhysicalPixels.scale;
        ({ scale: obj2.scale, fontScale: obj2.fontScale } = screenPhysicalPixels);
        screen = size1;
      } else {
        tmp = null;
        if (screen > null) {
          screen = _window;
        }
      }
      closure_1_3 = { window: _window, screen };
      tmp2 = closure_1_2;
      if (tmp2) {
        tmp3 = closure_1_1;
        tmp4 = closure_1_3;
        str = "change";
        emitResult = closure_1_1.emit("change", closure_1_3);
      } else {
        flag = true;
        closure_1_2 = true;
      }
      return;
    }
    static addEventListener(global, require) {
      defaultResult = closure_1_0.default(global === "change", "Trying to subscribe to unknown event: \"%s\"", global);
      return closure_1_1.addListener(global, require);
    }
  }
  closure_4 = Dimensions;
  const _default = tmp4.default;
  _default.addListener("didUpdateDimensions", () => {
  var arg0;

  const result = closure_4.set(arg0);

});
  const _default2 = tmp8.default;
  const result = Dimensions.set(_default2.getConstants().Dimensions);
  closure_5 = Dimensions;
}
