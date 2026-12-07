function f10775(arg0) {
  try {
  } catch (e) {
    const tmp3 = closure_1_3[arg0.key];
    let routeSource;
    if (tmp3 != null) {
      routeSource = tmp3.routeSource;
    }
    let tmp6 = routeSource === "layout";
    if (tmp6) {
      let hidden;
      if (tmp3 != null) {
        const options = tmp3.options;
        if (options != null) {
          hidden = options.hidden;
        }
      }
      tmp6 = hidden !== true;
    }
    return tmp6;
  }
}
