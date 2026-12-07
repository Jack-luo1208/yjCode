function loadLayout(arg0) {
  closure_0 = arg0;
  const obj = closure_6;
  if (obj.has(arg0)) {
    return obj.get(arg0);
  } else {
    const value = closure_7.get(arg0);
    const obj2 = closure_7;
    if (value) {
      return value;
    } else {
      const route = arg0.loadRoute();
      let tmp2 = typeof route === "object";
      if (typeof route === "object") {
        tmp2 = route !== null;
      }
      if (tmp2) {
        tmp2 = "then" in route;
      }
      if (tmp2) {
        tmp2 = typeof route.then === "function";
      }
      if (tmp2) {
        const resolved = Promise.resolve(route);
        const nextPromise = resolved.then(function() { /* body not rendered: F8637 */ }, () => { /* body not rendered: F8638 */ });
        nextPromise.catch(function() { /* body not rendered: F8639 */ });
        const result = obj2.set(arg0, nextPromise);
        return nextPromise;
      } else {
        return route;
      }
    }
  }
}
