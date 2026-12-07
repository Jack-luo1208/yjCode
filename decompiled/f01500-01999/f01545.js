function getCurrentProps(arg0) {
  let tmp3;
  try {
    tmp3 = arg0[closure_1_6];
  } catch (e) {
    let currentProps;
    if (tmp3 != null) {
      const stateNode = tmp3.stateNode;
      if (stateNode != null) {
        const canonical = stateNode.canonical;
        if (canonical != null) {
          currentProps = canonical.currentProps;
        }
      }
    }
    if (currentProps > null) {
      currentProps = {};
    }
    return currentProps;
  }
}
