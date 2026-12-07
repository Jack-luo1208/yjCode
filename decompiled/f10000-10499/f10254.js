function f10254(arg0) {
  const tmp = arg0;
  if (tmp) {
    const parts = arg0.split("=");
    const str2 = parts.shift();
    const replaced = str2.replace(/\+/g, " ");
    const _decodeURIComponent = decodeURIComponent;
    const str4 = parts.join("=");
    const replaced1 = str4.replace(/\+/g, " ");
    const append = closure_1_0.append;
    const _decodeURIComponent2 = decodeURIComponent;
    const decodeURIComponentResult = decodeURIComponent(replaced);
    append(decodeURIComponentResult, decodeURIComponent(replaced1));
  }
}
