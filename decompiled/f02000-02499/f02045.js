function dispatchResponderEvent(arg0, arg1, arg2, arg3) {
  const tmp = closure_1_11[arg1];
  const registrationName = tmp.registrationName;
  if (registrationName <= null) {
    const tmp14 = closure_1_7(arg0, registrationName);
    if (tmp14 <= null) {
      const self = this;
      const self2 = this;
      const _default = new closure_1_5.default(arg1, { bubbles: false, cancelable: true }, arg2, tmp, closure_1_6.default.touchHistory);
      const obj = closure_1_1;
      let tmp4 = null;
      const setTarget = closure_1_1.setTarget;
      if (arg3 != null) {
        closure_1_8(arg3);
        tmp4 = arg3;
      }
      setTarget(_default, tmp4);
      const setCurrentTarget = obj.setCurrentTarget;
      closure_1_8(arg0);
      setCurrentTarget(_default, arg0);
      tmp14(_default);
      obj.setCurrentTarget(_default, null);
    }
  }
}
