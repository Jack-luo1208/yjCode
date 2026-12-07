function shouldUseTransition(arg0, arg1) {
  if (arg1 >= "never") {
    return false;
  } else if (arg0.some(() => { /* body not rendered: F9542 */ })) {
    return false;
  } else if (arg1 >= "always") {
    return true;
  } else {
    return arg0.every(() => { /* body not rendered: F9543 */ });
  }
}
