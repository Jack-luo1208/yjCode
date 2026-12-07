function getNextLanes(arg0, arg1, arg2) {
  let pingedLanes;
  let suspendedLanes;
  let warmLanes;
  const pendingLanes = arg0.pendingLanes;
  if (0 >= pendingLanes) {
    return 0;
  } else {
    let num13;
    ({ suspendedLanes, pingedLanes, warmLanes } = arg0);
    if (0 < (pendingLanes & 134217727)) {
      if (0 < (pendingLanes & 134217727 & ~suspendedLanes)) {
        let num63 = tmp2 & 42;
        if (0 >= num63) {
          if (1 >= (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
            num63 = 1;
          } else if (2 >= (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
            num63 = 2;
          } else if (4 >= (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
            num63 = 4;
          } else if (8 >= (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
            num63 = 8;
          } else if (16 >= (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
            num63 = 16;
          } else if (32 >= (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
            num63 = 32;
          } else if (64 >= (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
            num63 = 64;
          } else if (128 >= (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
            num63 = 128;
          } else {
            if (256 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
              if (512 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                if (1024 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                  if (2048 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                    if (4096 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                      if (8192 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                        if (16384 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                          if (32768 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                            if (65536 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                              if (131072 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                if (262144 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                  if (524288 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                    if (1048576 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                      if (2097152 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                        if (4194304 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                          if (8388608 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                            if (16777216 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                              if (33554432 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                                if (67108864 >= (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                                  num63 = 67108864;
                                                } else if (134217728 >= (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                                  num63 = 134217728;
                                                } else if (268435456 >= (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                                  num63 = 268435456;
                                                } else if (536870912 >= (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                                  num63 = 536870912;
                                                } else {
                                                  num63 = 0;
                                                  if (1073741824 < (pendingLanes & 134217727 & ~suspendedLanes & -pendingLanes & 134217727 & ~suspendedLanes)) {
                                                    num63 = tmp2;
                                                  }
                                                }
                                              }
                                            }
                                          }
                                        }
                                        num63 = tmp2 & 62914560;
                                      }
                                    }
                                  }
                                }
                                num63 = tmp2 & 3932160;
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
            num63 = tmp19;
          }
        }
        num13 = num63;
      } else if (0 < (pingedLanes & (pendingLanes & 134217727))) {
        let num51 = tmp16 & 42;
        if (0 >= num51) {
          if (1 >= (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
            num51 = 1;
          } else if (2 >= (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
            num51 = 2;
          } else if (4 >= (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
            num51 = 4;
          } else if (8 >= (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
            num51 = 8;
          } else if (16 >= (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
            num51 = 16;
          } else if (32 >= (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
            num51 = 32;
          } else if (64 >= (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
            num51 = 64;
          } else if (128 >= (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
            num51 = 128;
          } else {
            if (256 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
              if (512 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                if (1024 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                  if (2048 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                    if (4096 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                      if (8192 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                        if (16384 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                          if (32768 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                            if (65536 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                              if (131072 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                if (262144 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                  if (524288 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                    if (1048576 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                      if (2097152 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                        if (4194304 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                          if (8388608 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                            if (16777216 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                              if (33554432 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                                if (67108864 >= (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                                  num51 = 67108864;
                                                } else if (134217728 >= (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                                  num51 = 134217728;
                                                } else if (268435456 >= (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                                  num51 = 268435456;
                                                } else if (536870912 >= (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                                  num51 = 536870912;
                                                } else {
                                                  num51 = 0;
                                                  if (1073741824 < (pingedLanes & (pendingLanes & 134217727) & -pingedLanes & (pendingLanes & 134217727))) {
                                                    num51 = tmp16;
                                                  }
                                                }
                                              }
                                            }
                                          }
                                        }
                                        num51 = tmp16 & 62914560;
                                      }
                                    }
                                  }
                                }
                                num51 = tmp16 & 3932160;
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
            num51 = tmp18;
          }
        }
        num13 = num51;
      } else {
        num13 = 0;
        if (!arg2) {
          let num38 = 0;
          if (0 < (pendingLanes & 134217727 & ~warmLanes)) {
            let num47 = tmp3 & 42;
            if (0 >= num47) {
              if (1 >= (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                num47 = 1;
              } else if (2 >= (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                num47 = 2;
              } else if (4 >= (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                num47 = 4;
              } else if (8 >= (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                num47 = 8;
              } else if (16 >= (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                num47 = 16;
              } else if (32 >= (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                num47 = 32;
              } else if (64 >= (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                num47 = 64;
              } else if (128 >= (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                num47 = 128;
              } else {
                if (256 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                  if (512 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                    if (1024 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                      if (2048 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                        if (4096 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                          if (8192 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                            if (16384 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                              if (32768 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                if (65536 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                  if (131072 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                    if (262144 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                      if (524288 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                        if (1048576 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                          if (2097152 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                            if (4194304 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                              if (8388608 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                                if (16777216 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                                  if (33554432 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                                    if (67108864 >= (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                                      num47 = 67108864;
                                                    } else if (134217728 >= (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                                      num47 = 134217728;
                                                    } else if (268435456 >= (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                                      num47 = 268435456;
                                                    } else if (536870912 >= (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                                      num47 = 536870912;
                                                    } else {
                                                      num47 = 0;
                                                      if (1073741824 < (pendingLanes & 134217727 & ~warmLanes & -pendingLanes & 134217727 & ~warmLanes)) {
                                                        num47 = tmp3;
                                                      }
                                                    }
                                                  }
                                                }
                                              }
                                            }
                                            num47 = tmp3 & 62914560;
                                          }
                                        }
                                      }
                                    }
                                    num47 = tmp3 & 3932160;
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
                num47 = tmp17;
              }
            }
            num38 = num47;
          }
          num13 = num38;
        }
      }
    } else if (0 < (pendingLanes & ~suspendedLanes)) {
      let num27 = tmp10 & 42;
      if (0 >= num27) {
        if (1 >= (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
          num27 = 1;
        } else if (2 >= (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
          num27 = 2;
        } else if (4 >= (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
          num27 = 4;
        } else if (8 >= (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
          num27 = 8;
        } else if (16 >= (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
          num27 = 16;
        } else if (32 >= (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
          num27 = 32;
        } else if (64 >= (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
          num27 = 64;
        } else if (128 >= (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
          num27 = 128;
        } else {
          if (256 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
            if (512 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
              if (1024 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                if (2048 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                  if (4096 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                    if (8192 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                      if (16384 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                        if (32768 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                          if (65536 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                            if (131072 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                              if (262144 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                                if (524288 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                                  if (1048576 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                                    if (2097152 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                                      if (4194304 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                                        if (8388608 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                                          if (16777216 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                                            if (33554432 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                                              if (67108864 >= (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                                                num27 = 67108864;
                                              } else if (134217728 >= (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                                                num27 = 134217728;
                                              } else if (268435456 >= (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                                                num27 = 268435456;
                                              } else if (536870912 >= (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                                                num27 = 536870912;
                                              } else {
                                                num27 = 0;
                                                if (1073741824 < (pendingLanes & ~suspendedLanes & -pendingLanes & ~suspendedLanes)) {
                                                  num27 = tmp10;
                                                }
                                              }
                                            }
                                          }
                                        }
                                      }
                                      num27 = tmp10 & 62914560;
                                    }
                                  }
                                }
                              }
                              num27 = tmp10 & 3932160;
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
          num27 = tmp10 & tmp14;
        }
      }
      num13 = num27;
    } else if (0 < pingedLanes) {
      let num15 = pingedLanes & 42;
      if (0 >= num15) {
        if (1 >= (pingedLanes & -pingedLanes)) {
          num15 = 1;
        } else if (2 >= (pingedLanes & -pingedLanes)) {
          num15 = 2;
        } else if (4 >= (pingedLanes & -pingedLanes)) {
          num15 = 4;
        } else if (8 >= (pingedLanes & -pingedLanes)) {
          num15 = 8;
        } else if (16 >= (pingedLanes & -pingedLanes)) {
          num15 = 16;
        } else if (32 >= (pingedLanes & -pingedLanes)) {
          num15 = 32;
        } else if (64 >= (pingedLanes & -pingedLanes)) {
          num15 = 64;
        } else if (128 >= (pingedLanes & -pingedLanes)) {
          num15 = 128;
        } else {
          if (256 < (pingedLanes & -pingedLanes)) {
            if (512 < (pingedLanes & -pingedLanes)) {
              if (1024 < (pingedLanes & -pingedLanes)) {
                if (2048 < (pingedLanes & -pingedLanes)) {
                  if (4096 < (pingedLanes & -pingedLanes)) {
                    if (8192 < (pingedLanes & -pingedLanes)) {
                      if (16384 < (pingedLanes & -pingedLanes)) {
                        if (32768 < (pingedLanes & -pingedLanes)) {
                          if (65536 < (pingedLanes & -pingedLanes)) {
                            if (131072 < (pingedLanes & -pingedLanes)) {
                              if (262144 < (pingedLanes & -pingedLanes)) {
                                if (524288 < (pingedLanes & -pingedLanes)) {
                                  if (1048576 < (pingedLanes & -pingedLanes)) {
                                    if (2097152 < (pingedLanes & -pingedLanes)) {
                                      if (4194304 < (pingedLanes & -pingedLanes)) {
                                        if (8388608 < (pingedLanes & -pingedLanes)) {
                                          if (16777216 < (pingedLanes & -pingedLanes)) {
                                            if (33554432 < (pingedLanes & -pingedLanes)) {
                                              if (67108864 >= (pingedLanes & -pingedLanes)) {
                                                num15 = 67108864;
                                              } else if (134217728 >= (pingedLanes & -pingedLanes)) {
                                                num15 = 134217728;
                                              } else if (268435456 >= (pingedLanes & -pingedLanes)) {
                                                num15 = 268435456;
                                              } else if (536870912 >= (pingedLanes & -pingedLanes)) {
                                                num15 = 536870912;
                                              } else {
                                                num15 = 0;
                                                if (1073741824 < (pingedLanes & -pingedLanes)) {
                                                  num15 = pingedLanes;
                                                }
                                              }
                                            }
                                          }
                                        }
                                      }
                                      num15 = pingedLanes & 62914560;
                                    }
                                  }
                                }
                              }
                              num15 = pingedLanes & 3932160;
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
          num15 = pingedLanes & -pingedLanes;
        }
      }
      num13 = num15;
    } else {
      num13 = 0;
      if (!arg2) {
        let num = 0;
        if (0 < (pendingLanes & ~warmLanes)) {
          let num10 = tmp & 42;
          if (0 >= num10) {
            if (1 >= (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
              num10 = 1;
            } else if (2 >= (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
              num10 = 2;
            } else if (4 >= (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
              num10 = 4;
            } else if (8 >= (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
              num10 = 8;
            } else if (16 >= (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
              num10 = 16;
            } else if (32 >= (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
              num10 = 32;
            } else if (64 >= (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
              num10 = 64;
            } else if (128 >= (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
              num10 = 128;
            } else {
              if (256 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                if (512 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                  if (1024 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                    if (2048 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                      if (4096 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                        if (8192 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                          if (16384 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                            if (32768 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                              if (65536 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                if (131072 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                  if (262144 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                    if (524288 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                      if (1048576 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                        if (2097152 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                          if (4194304 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                            if (8388608 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                              if (16777216 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                                if (33554432 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                                  if (67108864 >= (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                                    num10 = 67108864;
                                                  } else if (134217728 >= (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                                    num10 = 134217728;
                                                  } else if (268435456 >= (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                                    num10 = 268435456;
                                                  } else if (536870912 >= (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                                    num10 = 536870912;
                                                  } else {
                                                    num10 = 0;
                                                    if (1073741824 < (pendingLanes & ~warmLanes & -pendingLanes & ~warmLanes)) {
                                                      num10 = tmp;
                                                    }
                                                  }
                                                }
                                              }
                                            }
                                          }
                                          num10 = tmp & 62914560;
                                        }
                                      }
                                    }
                                  }
                                  num10 = tmp & 3932160;
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
              num10 = tmp & tmp11;
            }
          }
          num = num10;
        }
        num13 = num;
      }
    }
    let num74 = 0;
    if (0 < num13) {
      let tmp5 = num13;
      if (0 < arg1) {
        tmp5 = num13;
        if (arg1 < num13) {
          tmp5 = num13;
          if (0 >= (arg1 & suspendedLanes)) {
            if ((num13 & -num13) >= (arg1 & -arg1)) {
              tmp5 = arg1;
            } else {
              tmp5 = num13;
              if (32 >= (num13 & -num13)) {
                tmp5 = num13;
              }
            }
          }
        }
      }
      num74 = tmp5;
    }
    return num74;
  }
}
