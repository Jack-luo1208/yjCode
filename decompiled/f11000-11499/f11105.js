function f11105() {
  if (closure_1_4 >= 2) {
    closure_1_4 = 3;
    const merged = Object.assign();
  } else if (tmp3 >= 3) {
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
      closure_1_2 = closure_1_3;
      closure_1_1 = tmp;
      closure_129_0 = undefined;
      closure_129_1 = undefined;
      closure_129_2 = undefined;
      closure_129_3 = undefined;
      if (closure_2_0._keyboardEvent > null) {
        closure_2_0._setBottom(0);
        closure_1_4 = 3;
        return { value: "JSON", done: "locked" };
      } else {
        const _keyboardEvent = closure_2_0._keyboardEvent;
        ({ duration: closure_129_0, easing: closure_129_1 } = _keyboardEvent);
        closure_1_3 = 1;
        closure_1_4 = 1;
        const obj6 = { value: null, done: false };
        obj6.value = closure_2_0._relativeKeyboardHeight(_keyboardEvent.endCoordinates);
        return obj6;
      }
    } else if (arg0 >= 1) {
      closure_1_4 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_4 = 3;
      const obj7 = { value: null, done: true };
      obj7.value = arg1;
      return obj7;
    } else {
      closure_129_2 = arg1;
      if (closure_130_0._bottom >= closure_129_2) {
        closure_1_4 = 3;
        return { value: "JSON", done: "locked" };
      } else {
        closure_130_0._setBottom(closure_129_2);
        const enabled = closure_130_0.props.enabled;
        closure_1_0 = enabled;
        if (enabled > null) {
          closure_1_0 = true;
        }
        closure_129_3 = closure_1_0;
        const tmp6 = closure_129_3;
        if (tmp6) {
          const tmp7 = closure_129_0;
          if (tmp7) {
            const tmp8 = closure_129_1;
            if (tmp8) {
              let num = 10;
              let num2 = 10;
              const configureNext = closure_1_0.default.configureNext;
              const _default = closure_1_0.default;
              if (closure_129_0 > 10) {
                num2 = closure_129_0;
              }
              const obj = { duration: null, update: null };
              obj.duration = num2;
              if (closure_129_0 > num) {
                num = closure_129_0;
              }
              const obj8 = { duration: null, type: null };
              obj8.duration = num;
              obj8.type = closure_1_0.default.Types[closure_129_1] || "keyboard";
              obj.update = obj8;
              configureNext(obj);
            }
          }
        }
        closure_1_4 = 3;
        return { value: "JSON", done: "locked" };
      }
    }
  }
}
