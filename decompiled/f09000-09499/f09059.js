function onPress(arg0) {
  let flag2;
  if (closure_2_2().Platform.OS < "web") {
    let defaultPrevented;
    if (arg0 != null) {
      defaultPrevented = arg0.defaultPrevented;
    }
    flag2 = !defaultPrevented;
  } else {
    flag2 = false;
    if (arg0) {
      let defaultPrevented1;
      if (arg0 != null) {
        defaultPrevented1 = arg0.defaultPrevented;
      }
      let flag = false;
      if (!defaultPrevented1) {
        flag = false;
        if ("button" in arg0) {
          flag = false;
          if (!arg0.metaKey) {
            flag = false;
            if (!arg0.altKey) {
              flag = false;
              if (!arg0.ctrlKey) {
                flag = false;
                if (!arg0.shiftKey) {
                  if (arg0.button > null) {
                    const items = [, , , ];
                    items[0] = undefined;
                    items[1] = null;
                    items[2] = "";
                    items[3] = "self";
                    flag = false;
                    if (items.includes(arg0.currentTarget.target)) {
                      flag = true;
                    }
                  } else {
                    flag = false;
                  }
                }
              }
            }
          }
        }
      }
      flag2 = false;
      if (flag) {
        arg0.preventDefault();
        flag2 = true;
      }
    }
  }
  if (flag2) {
    const tmp7 = closure_1_0;
    const tmp8 = closure_1_1;
    if (!closure_2_3.emitDomLinkEvent(closure_1_0, closure_1_1)) {
      closure_1_2.linkTo(tmp7, tmp8);
    }
  }
}
