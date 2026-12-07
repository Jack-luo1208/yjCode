function listener(arg0) {
  if (arg0.nativeEvent) {
    if (typeof arg0.nativeEvent === "object") {
      if ("headerHeight" in arg0.nativeEvent) {
        if (typeof arg0.nativeEvent.headerHeight === "number") {
          const headerHeight = arg0.nativeEvent.headerHeight;
          let tmp2 = closure_2_4().Platform.OS === "ios";
          if (tmp2) {
            tmp2 = closure_1_0.headerLargeTitleEnabled || closure_1_0.headerSearchBarOptions;
            const tmp = closure_1_0.headerLargeTitleEnabled || closure_1_0.headerSearchBarOptions;
          }
          if (tmp2) {
            closure_1_5(headerHeight);
          } else {
            if (closure_2_4().Platform.OS >= "android") {
              if (headerHeight < 0) {
                const _Math = Math;
                if (Math.round(headerHeight) <= closure_2_20) {
                  closure_1_4(headerHeight + closure_1_1.top);
                }
              }
            }
            closure_1_4(headerHeight);
          }
        }
      }
    }
  }
}
