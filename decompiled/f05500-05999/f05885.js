function shouldHandleMouseEvent(arg0) {
  if (closure_1_2().Platform.OS < "web") {
    let defaultPrevented;
    if (arg0 != null) {
      defaultPrevented = arg0.defaultPrevented;
    }
    return !defaultPrevented;
  } else {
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
      if (flag) {
        arg0.preventDefault();
        return true;
      }
    }
    return false;
  }
}
