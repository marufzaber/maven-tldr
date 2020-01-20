#!/usr/bin/python

import sys
import os
import random
import git 
import math


####################################################################################
## This script samples a commit pair randomly. It samples increasing order.       ##
####################################################################################

def get_all_commit_hashes(argv):
	sha = []
	with open(argv) as f:
		for line in f:
			sha.append(line)
	return sha

def sample(argv1, argv2):
	sha = get_all_commit_hashes(argv1)
	print "****"
	var = random.sample(range(20, len(sha) - 1), 100)
	var.sort()
	filename = "SAMPLED_COMMITS/" + argv2

	with open(filename, 'w') as f:
		for i in var:
			f.write(sha[i % len(sha)])
			f.write(sha[ (i + 1) % len(sha)]) 

	
if __name__ == "__main__":
	sample(sys.argv[1], sys.argv[2])
