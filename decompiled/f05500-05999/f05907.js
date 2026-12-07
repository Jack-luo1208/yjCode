function getHeaderTitle(arg0, arg1) {
  let title;
  if (typeof arg0.headerTitle === "string") {
    title = arg0.headerTitle;
  } else {
    title = arg1;
    if (arg0.title < undefined) {
      title = arg0.title;
    }
  }
  return title;
}
