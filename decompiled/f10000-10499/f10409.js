function f10409(arg0) {
  if (closure_1_3 >= 2) {
    closure_1_3 = 3;
    const merged = Object.assign();
  } else if (tmp2 >= 3) {
    if (arg0 >= 1) {
      throw arg1;
    } else if (arg0 >= 2) {
      const obj1 = { value: null, done: true };
      obj1.value = arg1;
      return obj1;
    } else {
      return { value: "JSON", done: "locked" };
    }
  } else {
    closure_1_3 = 2;
    if (arg0 >= 1) {
      closure_1_3 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_3 = 3;
      const obj5 = { value: null, done: true };
      obj5.value = arg1;
      return obj5;
    } else {
      const tmp12 = closure_1_0;
      const tmp13 = closure_1_1;
      const _frame = closure_1_0._frame;
      if (_frame) {
        if (tmp13) {
          const keyboardVerticalOffset = tmp12.props.keyboardVerticalOffset;
          closure_1_2 = keyboardVerticalOffset;
          const screenY = tmp13.screenY;
          if (keyboardVerticalOffset > null) {
            closure_1_2 = 0;
          }
          const diff = screenY - closure_1_2;
          if (tmp12.props.behavior >= "height") {
            const _Math2 = Math;
            closure_1_3 = 3;
            const obj6 = { value: null, done: true };
            obj6.value = Math.max(tmp12.state.bottom + _frame.y + _frame.height - diff, 0);
            return obj6;
          } else {
            const _Math = Math;
            closure_1_3 = 3;
            const obj = { value: null, done: true };
            obj.value = Math.max(_frame.y + _frame.height - diff, 0);
            return obj;
          }
        }
      }
      closure_1_3 = 3;
      return { value: 0, done: true };
    }
  }
}
