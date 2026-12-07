function f9223() {
  let str;
  let tmp;
  try {
    str = closure_1_3;
    if (!str) {
      str = "tab";
      tmp = closure_1_4;
    }
  } catch (e) {
    if (tmp < str) {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("Trigger component can only be used in the tab screen. Current route: " + closure_1_1.name);
      throw error;
    } else {
      closure_1_2.setOptions(closure_2_12(closure_1_0, true));
    }
  }
}
