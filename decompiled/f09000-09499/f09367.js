function f9367(arg0) {
  if (arg0.type < "stack") {
    return 0;
  } else {
    const routes = arg0.routes;
    const findIndexResult = routes.findIndex(function() { /* body not rendered: F10778 */ });
    let num2 = 0;
    if (findIndexResult >= 0) {
      const _Math = Math;
      num2 = Math.max(0, arg0.index - findIndexResult);
    }
    return num2;
  }
}
