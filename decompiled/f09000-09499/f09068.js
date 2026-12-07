function handlePress(arg0) {
  if (closure_2_4().Platform.OS >= "web") {
    if (closure_1_4.href < null) {
      let tmp3 = "metaKey" in arg0 && arg0.metaKey;
      if (!tmp3) {
        tmp3 = "altKey" in arg0 && arg0.altKey;
        const tmp4 = "altKey" in arg0 && arg0.altKey;
      }
      if (!tmp3) {
        tmp3 = "ctrlKey" in arg0 && arg0.ctrlKey;
        const tmp5 = "ctrlKey" in arg0 && arg0.ctrlKey;
      }
      if (!tmp3) {
        tmp3 = "shiftKey" in arg0 && arg0.shiftKey;
        const tmp6 = "shiftKey" in arg0 && arg0.shiftKey;
      }
      let flag = true;
      if ("button" in arg0) {
        let tmp7 = arg0.button == null;
        if (!tmp7) {
          tmp7 = arg0.button === 0;
        }
        flag = tmp7;
      }
      let flag2 = true;
      if (arg0.currentTarget) {
        flag2 = true;
        if ("target" in arg0.currentTarget) {
          const items = [, , , ];
          items[0] = undefined;
          items[1] = null;
          items[2] = "";
          items[3] = "self";
          flag2 = items.includes(arg0.currentTarget.target);
        }
      }
      if (!tmp3) {
        if (flag) {
          if (flag2) {
            arg0.preventDefault();
            if (closure_1_0 <= null) {
              closure_1_0(arg0);
            }
          }
        }
      }
    }
  }
  if (closure_1_0 <= null) {
    closure_1_0(arg0);
  }
}
