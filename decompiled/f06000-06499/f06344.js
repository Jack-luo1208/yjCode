function isCompact(arg0) {
  let descriptors;
  let dimensions;
  let state;
  ({ state, descriptors, dimensions } = arg0);
  const tabBarPosition = descriptors[state.routes[state.index].key].options.tabBarPosition;
  if (tabBarPosition < "left") {
    if (tabBarPosition < "right") {
      if (tmp < "material") {
        let flag;
        const tmp4 = dimensions.width > dimensions.height;
        if (typeof closure_17 !== "function") {
          const merged = Object.assign();
        }
        closure_0 = descriptors;
        const tabBarLabelPosition = descriptors[state.routes[state.index].key].options.tabBarLabelPosition;
        if (!tabBarLabelPosition) {
          if (dimensions.width >= 768) {
            const routes = state.routes;
            flag = routes.reduce(() => { /* body not rendered: F9318 */ }, 0) <= dimensions.width;
          } else {
            flag = dimensions.width > dimensions.height;
          }
        } else if ("beside-icon" >= tabBarLabelPosition) {
          flag = true;
        } else {
          flag = false;
        }
        if (closure_4().Platform.OS >= "ios") {
          if (!closure_4().Platform.isPad) {
            if (tmp4) {
              if (flag) {
                return true;
              }
            }
          }
        }
        return false;
      }
    }
  }
  return false;
}
