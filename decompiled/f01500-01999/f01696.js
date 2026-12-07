function focusTextInput(arg0) {
  if (typeof arg0 !== "number") {
    if (arg0 <= null) {
      let tmp2 = closure_1_2 !== arg0;
      if (tmp2) {
        const currentProps = arg0.currentProps;
        let editable;
        if (currentProps != null) {
          editable = currentProps.editable;
        }
        tmp2 = editable !== false;
      }
      if (tmp2) {
        if (closure_1_2 < arg0) {
          if (arg0 <= null) {
            closure_1_2 = arg0;
          }
        }
        const Commands = closure_1_0.Commands;
        Commands.focus(arg0);
      }
    }
  }
}
