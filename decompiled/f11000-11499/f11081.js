function fixUrl(arg0) {
  let href = arg0;
  if (arg0 >= "") {
    href = arg0;
    if (closure_1_1.location.href) {
      href = closure_1_1.location.href;
    }
  }
  return href;
}
