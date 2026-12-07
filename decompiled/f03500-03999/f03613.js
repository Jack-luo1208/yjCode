function bounce(arg0) {
  if (arg0 < 0.36363636363636365) {
    return 7.5625 * arg0 * arg0;
  } else if (arg0 < 0.7272727272727273) {
    const diff = arg0 - 0.5454545454545454;
    return 7.5625 * diff * diff + 0.75;
  } else if (arg0 < 0.9090909090909091) {
    const diff1 = arg0 - 0.8181818181818182;
    return 7.5625 * diff1 * diff1 + 0.9375;
  } else {
    const diff2 = arg0 - 0.9545454545454546;
    return 7.5625 * diff2 * diff2 + 0.984375;
  }
}
