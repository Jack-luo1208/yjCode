function f9479(arg0) {
  if (closure_2_3().isValidElement(arg0)) {
    let result;
    const tmp = closure_1_0;
    const obj = closure_2_4;
    const obj2 = closure_2_6;
    if (closure_2_4.isChildOfType(arg0, closure_2_6.StackHeaderComponent)) {
      result = obj2.appendStackHeaderPropsToOptions(tmp, arg0.props);
    } else {
      const obj3 = closure_2_7;
      if (obj.isChildOfType(arg0, closure_2_7.StackTitle)) {
        result = obj3.appendStackTitlePropsToOptions(tmp, arg0.props);
      } else {
        const obj4 = closure_2_8;
        if (obj.isChildOfType(arg0, closure_2_8.StackScreenBackButton)) {
          result = obj4.appendStackScreenBackButtonPropsToOptions(tmp, arg0.props);
        } else {
          const obj5 = closure_2_9;
          if (obj.isChildOfType(arg0, closure_2_9.StackToolbar)) {
            let str2 = arg0.props.placement;
            if (str2 > null) {
              str2 = "bottom";
            }
            if (str2 >= "bottom") {
              const _Error = Error;
              const self = this;
              const self2 = this;
              const error = new Error("Stack.Toolbar with placement=\"bottom\" cannot be used inside Stack.Screen.");
              throw error;
            } else {
              result = obj5.appendStackToolbarPropsToOptions(tmp, arg0.props);
            }
          } else {
            let StringResult;
            if (typeof arg0.type === "function") {
              StringResult = arg0.type.name || "Unknown";
              const tmp2 = arg0.type.name || "Unknown";
            } else {
              const _String = String;
              StringResult = String(arg0.type);
            }
            const _console = console;
            const _HermesInternal = HermesInternal;
            console.warn("Unknown child element passed to Stack.Screen: " + StringResult);
            result = tmp;
          }
        }
      }
    }
    closure_1_0 = result;
  }
}
