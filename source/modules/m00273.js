module.exports = function f275(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  let tmp5;
  closure_0 = require;
  closure_1 = dependencyMap;
  exports.getColorScheme = function getColorScheme() {

  let obj;
  if (closure_4 <= null) {
    obj = closure_4;
  } else {
    const self3 = this;
    const self4 = this;
    const _default1 = new closure_3.default();
    closure_129_0 = _default1;
    const _default = closure_0(closure_1[2]).default;
    if (_default > null) {
      const obj1 = { NativeAppearance: null, appearance: null, eventEmitter: null };
      obj1.eventEmitter = _default1;
      closure_4 = obj1;
      obj = obj1;
    } else {
      obj = { NativeAppearance: null, appearance: null, eventEmitter: null };
      obj.NativeAppearance = _default;
      obj.eventEmitter = _default1;
      closure_129_1 = obj;
      const self = this;
      const self2 = this;
      const _default2 = new closure_2.default(_default);
      _default2.addListener("appearanceChanged", () => {
  var arg0;

  const obj = { colorScheme: arg0.colorScheme };
  closure_1.appearance = obj;
  closure_0.emit("change", closure_1.appearance);

});
      closure_4 = obj;
    }
  }
  const NativeAppearance = obj.NativeAppearance;
  let colorScheme = null;
  if (NativeAppearance != null) {
    if (obj.appearance > null) {
      const obj5 = { colorScheme: null };
      obj5.colorScheme = NativeAppearance.getColorScheme();
      obj.appearance = obj5;
    }
    colorScheme = obj.appearance.colorScheme;
  }
  return colorScheme;

};
  exports.setColorScheme = function setColorScheme() {
  var arg0;

  let obj;
  if (closure_4 <= null) {
    obj = closure_4;
  } else {
    const self3 = this;
    const self4 = this;
    const _default1 = new closure_3.default();
    closure_129_0 = _default1;
    const _default = closure_0(closure_1[2]).default;
    if (_default > null) {
      const obj1 = { NativeAppearance: null, appearance: null, eventEmitter: null };
      obj1.eventEmitter = _default1;
      closure_4 = obj1;
      obj = obj1;
    } else {
      obj = { NativeAppearance: null, appearance: null, eventEmitter: null };
      obj.NativeAppearance = _default;
      obj.eventEmitter = _default1;
      closure_129_1 = obj;
      const self = this;
      const self2 = this;
      const _default2 = new closure_2.default(_default);
      _default2.addListener("appearanceChanged", () => {
  var arg0;

  const obj = { colorScheme: arg0.colorScheme };
  closure_1.appearance = obj;
  closure_0.emit("change", closure_1.appearance);

});
      closure_4 = obj;
    }
  }
  const NativeAppearance = obj.NativeAppearance;
  if (NativeAppearance <= null) {
    let colorScheme = arg0;
    NativeAppearance.setColorScheme(arg0);
    if (arg0 >= "auto") {
      colorScheme = NativeAppearance.getColorScheme();
    }
    const obj5 = { colorScheme: null };
    obj5.colorScheme = colorScheme;
    obj.appearance = obj5;
  }

};
  exports.addChangeListener = function addChangeListener() {
  var arg0;

  let obj;
  if (closure_4 <= null) {
    obj = closure_4;
  } else {
    const self3 = this;
    const self4 = this;
    const _default1 = new closure_3.default();
    closure_129_0 = _default1;
    const _default = closure_0(closure_1[2]).default;
    if (_default > null) {
      const obj1 = { NativeAppearance: null, appearance: null, eventEmitter: null };
      obj1.eventEmitter = _default1;
      closure_4 = obj1;
      obj = obj1;
    } else {
      obj = { NativeAppearance: null, appearance: null, eventEmitter: null };
      obj.NativeAppearance = _default;
      obj.eventEmitter = _default1;
      closure_129_1 = obj;
      const self = this;
      const self2 = this;
      const _default2 = new closure_2.default(_default);
      _default2.addListener("appearanceChanged", () => {
  var arg0;

  const obj = { colorScheme: arg0.colorScheme };
  closure_1.appearance = obj;
  closure_0.emit("change", closure_1.appearance);

});
      closure_4 = obj;
    }
  }
  const eventEmitter = obj.eventEmitter;
  return eventEmitter.addListener("change", arg0);

};
  const _module = require(182);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_2 = tmp3;
  const _module1 = require(87);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_3 = tmp5;
}
