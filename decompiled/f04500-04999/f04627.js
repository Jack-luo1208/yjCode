function isBlob(arg0) {
  if (typeof arg0 !== "object") {
    return false;
  } else if ("arrayBuffer" in arg0) {
    if ("type" in arg0) {
      return true;
    } else {
      return false;
    }
  } else {
    return false;
  }
}
