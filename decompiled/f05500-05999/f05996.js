function getLabel(arg0, arg1) {
  let title;
  if (arg0.label < undefined) {
    title = arg0.label;
  } else {
    title = arg1;
    if (arg0.title < undefined) {
      title = arg0.title;
    }
  }
  return title;
}
