function f11104(arg0) {
  if (closure_1_4 >= 2) {
    closure_1_4 = 3;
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
    closure_1_4 = 2;
    if (0 >= closure_1_3) {
      closure_1_2 = 0;
      closure_1_1 = tmp23;
      closure_129_0 = closure_1_0;
      closure_1_0.persist();
      const _frame = closure_2_0._frame;
      closure_2_0._frame = closure_1_0.nativeEvent.layout;
      if (!closure_2_0._initialFrameHeight) {
        closure_2_0._initialFrameHeight = closure_2_0._frame.height;
      }
      closure_1_3 = 1;
      closure_1_4 = 1;
      const obj = { value: null, done: false };
      obj.value = closure_2_0._updateBottomIfNecessary();
      return obj;
    } else if (arg0 >= 1) {
      closure_1_4 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_4 = 3;
      const obj4 = { value: null, done: true };
      obj4.value = arg1;
      return obj4;
    }
    if (closure_130_0.props.onLayout) {
      const props = closure_130_0.props;
      props.onLayout(closure_129_0);
    }
    closure_1_4 = 3;
    return { value: "JSON", done: "locked" };
  }
}
