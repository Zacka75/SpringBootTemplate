package my.maven.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

import my.maven.project.entity.Groups;

/**
 * 
 * @author andrea
 * @Created 04 Maggio 2023
 * 
 * https://docs.spring.io/spring-data/rest/docs/current/reference/html/
 * https://www.baeldung.com/spring-data-rest-intro
 * 
 * Spring Data REST may be used to deliver HATEOAS RESTful resources that are nested within Spring Data repositories.
 * we can expose RESTful API around Spring Data Repositories.
 *
 */
@Repository
//@RepositoryRestResource
//"groupses" : {
//   "href" : "http://127.0.0.1:8082/Template/rest/groupses{?page,size,sort}",
//   "templated" : true
//},
@RepositoryRestResource(collectionResourceRel = "gruppi", path = "groups") // NON OBBLIGATORIA SERVE PER RIDEFINIRE LO USERS IN UN ALTRO NOME NEL JSON DI OUTPUT
public interface GroupsRepository extends JpaRepository<Groups, Long> {
	
//	FIND BY ENABLE /Template/rest 200-{
//		  "_links" : {
//		    "grantses" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/grantses{?page,size,sort}",
//		      "templated" : true
//		    },
//		    "detailses" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/detailses{?page,size,sort}",
//		      "templated" : true
//		    },
//		    "gruppi" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups{?page,size,sort}",
//		      "templated" : true
//		    },
//		    "vClientiCensitis" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/vClientiCensitis{?page,size,sort}",
//		      "templated" : true
//		    },
//		    "roleses" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/roleses{?page,size,sort}",
//		      "templated" : true
//		    },
//		    "userses" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/userses{?page,size,sort}",
//		      "templated" : true
//		    },
//		    "profile" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/profile"
//		    }
//		  }
//		}200
//		FIND ALL /Template/rest/groups 200-{
//		  "_embedded" : {
//		    "gruppi" : [ {
//		      "code" : "1",
//		      "description" : "Role Desc",
//		      "enable" : false,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/1"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/1"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/1/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/1/users"
//		        }
//		      }
//		    }, {
//		      "code" : "2",
//		      "description" : "Group Desc22",
//		      "enable" : false,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/2"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/2"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/2/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/2/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8/users"
//		        }
//		      }
//		    } ]
//		  },
//		  "_links" : {
//		    "self" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups{?page,size,sort}",
//		      "templated" : true
//		    },
//		    "profile" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/profile/groups"
//		    },
//		    "search" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/search"
//		    }
//		  },
//		  "page" : {
//		    "size" : 20,
//		    "totalElements" : 8,
//		    "totalPages" : 1,
//		    "number" : 0
//		  }
//		}200
//		FIND ALL ORD /Template/rest/groups?page=0&size=5&sort=code,desc 200-{
//		  "_embedded" : {
//		    "gruppi" : [ {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8/users"
//		        }
//		      }
//		    }, {
//		      "code" : "2",
//		      "description" : "Group Desc22",
//		      "enable" : false,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/2"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/2"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/2/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/2/users"
//		        }
//		      }
//		    }, {
//		      "code" : "1",
//		      "description" : "Role Desc",
//		      "enable" : false,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/1"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/1"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/1/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/1/users"
//		        }
//		      }
//		    } ]
//		  },
//		  "_links" : {
//		    "self" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups"
//		    },
//		    "profile" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/profile/groups"
//		    },
//		    "search" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/search"
//		    }
//		  },
//		  "page" : {
//		    "size" : 20,
//		    "totalElements" : 8,
//		    "totalPages" : 1,
//		    "number" : 0
//		  }
//		}200
//		FIND BY ID /Template/rest/groups/1 200-{
//		  "code" : "1",
//		  "description" : "Role Desc",
//		  "enable" : false,
//		  "_links" : {
//		    "self" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/1"
//		    },
//		    "groups" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/1"
//		    },
//		    "role" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/1/role"
//		    },
//		    "users" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/1/users"
//		    }
//		  }
//		}200
//		FIND BY ID /Template/rest/groups/2 200-{
//		  "code" : "2",
//		  "description" : "Group Desc22",
//		  "enable" : false,
//		  "_links" : {
//		    "self" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/2"
//		    },
//		    "groups" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/2"
//		    },
//		    "role" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/2/role"
//		    },
//		    "users" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/2/users"
//		    }
//		  }
//		}200
//		FIND CUSTOM /Template/rest/groups/search 200-{
//		  "_links" : {
//		    "findByEnable" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/search/findByEnable{?enable}",
//		      "templated" : true
//		    },
//		    "self" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/search"
//		    }
//		  }
//		}200
//		FIND BY ENABLE /Template/rest/groups/search/findByEnable 200-{
//		  "_embedded" : {
//		    "gruppi" : [ ]
//		  },
//		  "_links" : {
//		    "self" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/search/findByEnable"
//		    }
//		  }
//		}200
//		FIND BY ENABLE /Template/rest/groups/search/findByEnable?enable=1 200-{
//		  "_embedded" : {
//		    "gruppi" : [ {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8/users"
//		        }
//		      }
//		    } ]
//		  },
//		  "_links" : {
//		    "self" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/search/findByEnable?enable=1"
//		    }
//		  }
//		}200
//		FIND BY ENABLE /Template/rest/groups/search/findByEnable?enable=0 200-{
//		  "_embedded" : {
//		    "gruppi" : [ {
//		      "code" : "1",
//		      "description" : "Role Desc",
//		      "enable" : false,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/1"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/1"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/1/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/1/users"
//		        }
//		      }
//		    }, {
//		      "code" : "2",
//		      "description" : "Group Desc22",
//		      "enable" : false,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/2"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/2"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/2/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/2/users"
//		        }
//		      }
//		    } ]
//		  },
//		  "_links" : {
//		    "self" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/search/findByEnable?enable=0"
//		    }
//		  }
//		}200
//		FIND BY ENABLE /Template/rest/groups/search/findByEnable?enable=true 200-{
//		  "_embedded" : {
//		    "gruppi" : [ {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/3/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/4/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/5/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/6/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/7/users"
//		        }
//		      }
//		    }, {
//		      "code" : "3",
//		      "description" : "Group Desc3",
//		      "enable" : true,
//		      "_links" : {
//		        "self" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8"
//		        },
//		        "groups" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8"
//		        },
//		        "role" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8/role"
//		        },
//		        "users" : {
//		          "href" : "http://127.0.0.1:8082/Template/rest/groups/8/users"
//		        }
//		      }
//		    } ]
//		  },
//		  "_links" : {
//		    "self" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/search/findByEnable?enable=true"
//		    }
//		  }
//		}200
//		MODIFY POST /Template/rest/groups/ 200-{
//		  "code" : "3",
//		  "description" : "Group Desc3",
//		  "enable" : true,
//		  "_links" : {
//		    "self" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/9"
//		    },
//		    "groups" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/9"
//		    },
//		    "role" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/9/role"
//		    },
//		    "users" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/9/users"
//		    }
//		  }
//		}201
//		MODIFY PUT /Template/rest/groups/ 200-{
//		  "code" : "2",
//		  "description" : "Group Desc2",
//		  "enable" : false,
//		  "_links" : {
//		    "self" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/2"
//		    },
//		    "groups" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/2"
//		    },
//		    "role" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/2/role"
//		    },
//		    "users" : {
//		      "href" : "http://127.0.0.1:8082/Template/rest/groups/2/users"
//		    }
//		  }
//		}200
//		MODIFY DELETE /Template/rest/groups/ 200-204

//	@Override
	@RestResource(path = "findByEnable", rel = "findByEnable", exported = true)
	public List<Groups> findByEnable(@Param("enable") Boolean enable);

//	@Override
//	@RestResource(exported = false)
//	void delete(Long id);
	
//	@PreAuthorize("hasRole('ROLE_ADMIN')") 
//	@Override
//	void deleteById(UUID aLong);
//
//	@PreAuthorize("hasRole('ROLE_ADMIN')")
//	@Override
//	void delete(Order order);
//
//	@PreAuthorize("hasRole('ROLE_ADMIN')")
//	@Override
//	void deleteAll(Iterable<? extends Order> orders);
//
//	@PreAuthorize("hasRole('ROLE_ADMIN')")
//	@Override
//	void deleteAll();
	  
}
