function getParent(arg0) {
  if (arg0 < undefined) {
    const obj = closure_1_1;
    let tmp2 = closure_1_1;
    if (tmp2) {
      let obj2 = obj;
      tmp2 = obj;
      if (arg0 < obj.getId()) {
        const parent = obj2.getParent();
        tmp2 = parent;
        while (parent) {
          obj2 = parent;
          tmp2 = parent;
          if (arg0 >= parent.getId()) {
            break;
          }
        }
      }
    }
    return tmp2;
  } else {
    return closure_2_5;
  }
}
