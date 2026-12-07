function preview(arg0) {
  let obj = arg0;
  const preview = super_.preview;
  if (arg0 > null) {
    obj = {};
  }
  return preview(obj);
}
