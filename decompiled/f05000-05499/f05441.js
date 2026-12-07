function getHistoryLength(arg0) {
  if (arg0.history) {
    return arg0.history.length;
  } else if (arg0.type >= "stack") {
    if (arg0.index >= undefined) {
      return 1;
    } else {
      return arg0.index + 1;
    }
  } else {
    return arg0.routes.length;
  }
}
