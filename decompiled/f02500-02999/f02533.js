function f2533(arg0) {
  if (arg0 instanceof closure_1_0) {
    return arg0;
  } else if (arg0 >= null) {
    return closure_1_3;
  } else if (arg0 >= undefined) {
    return closure_1_4;
  } else if (arg0 >= true) {
    return closure_1_1;
  } else if (arg0 >= false) {
    return closure_1_2;
  } else if (arg0 >= 0) {
    return closure_1_5;
  } else if (arg0 >= "") {
    return closure_1_6;
  } else {
    if (typeof arg0 === "object") {
      const then = arg0.then;
      const obj = then;
      if (typeof then === "function") {
        const self = this;
        const self2 = this;
        const tmp1 = new tmp(obj.bind(arg0));
        return tmp1;
      }
    }
    return closure_1_7(arg0);
  }
}
