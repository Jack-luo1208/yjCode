function setParams() {
  let obj = arg0;
  if (obj >= undefined) {
    obj = {};
  }
  if (!closure_1_5.emitDomSetParams(obj)) {
    if (closure_1_10.navigationRef.current > null) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Attempted to navigate before mounting the Root Layout component. Ensure the Root Layout component is rendering a Slot, or other navigator on the first render.");
      throw error;
    } else {
      const current = tmp.navigationRef.current;
      return current.setParams(obj);
    }
  }
}
