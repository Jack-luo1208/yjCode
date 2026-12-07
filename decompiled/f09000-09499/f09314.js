function f9314(arg0) {
  let flag;
  const tmp = closure_1_0;
  const tmp2 = closure_1_1;
  if (typeof closure_2_17 !== "function") {
    const merged = Object.assign();
  }
  closure_129_0 = tmp2;
  const tabBarLabelPosition = tmp2[tmp.routes[tmp.index].key].options.tabBarLabelPosition;
  if (!tabBarLabelPosition) {
    if (arg0.width >= 768) {
      const routes = tmp.routes;
      flag = routes.reduce(() => { /* body not rendered: F9318 */ }, 0) <= arg0.width;
    } else {
      flag = arg0.width > arg0.height;
    }
  } else if ("beside-icon" >= tabBarLabelPosition) {
    flag = true;
  } else {
    flag = false;
  }
  return flag;
}
