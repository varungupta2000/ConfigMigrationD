import sys
import json
import requests
from requests.auth import HTTPBasicAuth
from datetime import datetime 
from dateutil import parser
jira_url = "https://pinelabsgroups.atlassian.net"
jira_username = sys.argv[1] 
jira_api_token = sys.argv[2]  
api_endpoint = f"{jira_url}/rest/api/2/issue/"+sys.argv[3]
 

response = requests.get(
    api_endpoint,
    auth=HTTPBasicAuth(jira_username, jira_api_token)
)

data = response.json()

if response.status_code == 200:
    matching_issues=[]
    for issue in data['fields']['subtasks']:
        if issue.get('fields', {}).get('summary') == "Please Provide CRB Approval":
            if issue.get('fields', {}).get('status').get('name') != "Approved":
                print(f"Need to get approvals")
                exit(1)
        if issue.get('fields', {}).get('summary') == "Please Provide Observability Approval":
            if issue.get('fields', {}).get('status').get('name') != "Approved":
                print("Need to get Observability approval")
                exit(1)
        if issue.get('fields', {}).get('summary') == "Please Provide CAB Approval":
            if issue.get('fields', {}).get('status').get('name') != "Approved":
                print("Need to get CAB approval")
                exit(1)
        if issue.get('fields', {}).get('summary') == "Please Provide InfoSec Approval":
            if issue.get('fields', {}).get('status').get('name') != "Approved":
                print("Need to get InfoSec approval")
                exit(1)
        if issue.get('fields', {}).get('summary') == "Please Provide UAT Approval":
            if issue.get('fields', {}).get('status').get('name') != "Approved":
                print("Need to get UAT approval")
                exit(1)
else:
    print(f"Failed to connect to Jira API. Status code: {response.status_code}")
    exit(1)

print(f"Got all the approvals")

start_time = parser.isoparse(data['fields']['customfield_10230'])
end_time = parser.isoparse(data['fields']['customfield_10101'])
now = datetime.now(start_time.tzinfo)

if now < start_time:
    print("you are too early to start  :) ")
    exit(1)
elif now > end_time:
    print("you are too late to start :( ")
    exit(1)
else:
    print("You are good to go :)")
