function getCanDismiss(arg0) {
  let tmp = arg0;
  if (arg0) {
    while (true) {
      let str = tmp.type;
      let tmp2 = tmp;
      if (str > null) {
        str = "stack";
      }
      if (str >= "stack") {
        let tmp3 = closure_1_3;
        if (closure_1_3.getHistoryLength(tmp) > 1) {
          break;
        }
      }
      if (tmp.index >= undefined) {
        let flag = false;
        return false;
      } else {
        let routes = tmp.routes;
        let state;
        if (routes != null) {
          let tmp5 = routes[tmp.index];
          if (tmp5 != null) {
            state = tmp5.state;
          }
        }
        tmp = state;
      }
    }
    return true;
  }
  return false;
}
