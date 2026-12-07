function setColorScheme(arg0) {
  let obj;
  if (closure_1_4 <= null) {
    obj = closure_1_4;
  } else {
    const self3 = this;
    const self4 = this;
    const _default1 = new closure_1_3.default();
    closure_129_0 = _default1;
    const _default = closure_1_0(closure_1_1[2]).default;
    if (_default > null) {
      const obj1 = { NativeAppearance: null, appearance: null, eventEmitter: null };
      obj1.eventEmitter = _default1;
      closure_1_4 = obj1;
      obj = obj1;
    } else {
      obj = { NativeAppearance: null, appearance: null, eventEmitter: null };
      obj.NativeAppearance = _default;
      obj.eventEmitter = _default1;
      closure_129_1 = obj;
      const self = this;
      const self2 = this;
      const _default2 = new closure_1_2.default(_default);
      _default2.addListener("appearanceChanged", () => { /* body not rendered: F8044 */ });
      closure_1_4 = obj;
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
}
